package org.sistema.graduados.graduados_backend.service;

import com.google.zxing.WriterException;
import org.bson.types.ObjectId;
import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.CredentialResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.user.WorkHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.exception.Post.UserUnauthorizedException;
import org.sistema.graduados.graduados_backend.exception.QR.FailToGenerateQRException;
import org.sistema.graduados.graduados_backend.exception.User.EducationHistoryNotFoundException;
import org.sistema.graduados.graduados_backend.exception.User.UserAlreadyExistsException;
import org.sistema.graduados.graduados_backend.exception.User.UserIsAlreadyApproveException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.Tokens.CredentialToken;
import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedIDRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.*;
import org.sistema.graduados.graduados_backend.utils.RandomGeneratorHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final LoginResponseFactory loginResponseFactory;
    private final ValidatedIDRepository validatedIDRepository;
    private final ValidatedCredentialRepository validatedCredentialRepository;
    private final ValidateCredentialTokenServiceImpl validateCredentialTokenService;
    private final EmailService emailService;
    private final AbilitiesMapper abilitiesMapper;
    private final UserMapper userMapper;
    private final CompaniesService companiesService;
    private final AbilitiesService abilitiesService;

    @Value("${front.app.uri}")
    private String frontAppUri;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           LoginResponseFactory loginResponseFactory,
                           ValidatedIDRepository validatedIDRepository,
                           EmailService emailService, ValidatedCredentialRepository validatedCredentialRepository,
                           ValidateCredentialTokenServiceImpl validateCredentialTokenService,
                           AbilitiesMapper abilitiesMapper,
                           UserMapper userMapper, CompaniesService companiesService, AbilitiesService abilitiesService) {
        this.userRepository = userRepository;
        this.loginResponseFactory = loginResponseFactory;
        this.companiesService = companiesService;
        this.abilitiesService = abilitiesService;
        this.mapper = new ModelMapper();
        this.passwordEncoder = passwordEncoder;
        this.validatedIDRepository = validatedIDRepository;
        this.emailService = emailService;
        this.validatedCredentialRepository = validatedCredentialRepository;
        this.validateCredentialTokenService = validateCredentialTokenService;
        this.abilitiesMapper = abilitiesMapper;
        this.userMapper = userMapper;
    }

    @Override
    public List<UserResponseDTO> getUsers() {
        var users = userRepository.findAll();
        if (users.isEmpty()) return new ArrayList<>();
        return users.stream()
                .map(userMapper::mapToUserResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getCurrentUserWithAbilities() {
        var currentUser = getCurrentUser();
        currentUser.calculateAllAbilities();
        return userMapper.mapToUserResponseDTO(currentUser);
    }

    @Override
    public UserResponseDTO getCurrentUserDTO() {
        return userMapper.mapToUserResponseDTO(getCurrentUser());
    }

    @Override
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    @Override
    public UserResponseDTO getUserById(String userId) {
        var user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            throw new UserNotFoundException("User not found");
        }

        user.calculateAllAbilities();

        return userMapper.mapToUserResponseDTO(user);
    }

    @Override
    public UserResponseDTO createUser(RegisterUserDTO userCreateDTO) {
        User user = mapper.map(userCreateDTO, User.class);
        user.setEmail(userCreateDTO.getEmail().toLowerCase());

        var userExists = verifyExistence(user.getEmail(), new DocumentIdentifier(DocumentType.valueOf(userCreateDTO.getDocumentType()),
                userCreateDTO.getDocumentValue()));
        if (!userExists.getEmailAvailable()) {
            throw new UserAlreadyExistsException("User already exists");
        }
        if (!userExists.getDniAvailable()) {
            throw new UserAlreadyExistsException("An account with this Document already exists");
        }

        userCreateDTO.getAbilities().forEach(abilitiesService::addAbility);
        userCreateDTO.getEducationalHistories().forEach(educationalHistory ->
                educationalHistory.getAbilities().forEach(abilitiesService::addAbility));
        userCreateDTO.getWorkHistories().forEach(workHistory ->
                workHistory.getAbilities().forEach(abilitiesService::addAbility));

        user.setWorkHistories(abilitiesMapper.mapToWorkHistoryList(userCreateDTO.getWorkHistories()));
        user.setEducationalHistories(abilitiesMapper.mapToEducationalHistoryList(userCreateDTO.getEducationalHistories()));
        user.setAbilities(abilitiesMapper.mapAbilities(userCreateDTO.getAbilities()));

        user.setPassword(passwordEncoder.encode(userCreateDTO.getPassword()));
        user.setAdmin(false);
        user.setPendingApprove(false);
        if(validatedIDRepository.existsByTypeAndNumber(user.getDocumentType(),user.getDocumentValue())){
            user.setValidatedDocumentIdentifier(true);
        }
        user.getWorkHistories().forEach(workHistory -> {
            try {
                companiesService.addCompany(workHistory.getEmployerName());
            } catch (IOException e) {
                throw new RuntimeException("Error adding company");
            }
        });

        var userCreated = userRepository.save(user);
        return userMapper.mapToUserResponseDTO(userCreated);
    }

    @Override
    public UserResponseDTO updateUser(UpdateUserDTO newInfo) {
        var user = getCurrentUser();
        var newEmail = newInfo.getEmail().toLowerCase();

        var userExists = verifyExistence(newEmail,
                new DocumentIdentifier(DocumentType.valueOf(newInfo.getDocumentType()),
                        newInfo.getDocumentValue()));
        if (!newEmail.equals(user.getEmail()) && !userExists.getEmailAvailable()) {
            throw new UserAlreadyExistsException("There's already an user with that email");
        }
        if (!newInfo.getDocumentType().equals(user.getDocumentType().toString())
                && !newInfo.getDocumentValue().equals(user.getDocumentValue())
                && !userExists.getDniAvailable()) {
            throw new UserAlreadyExistsException("There's already an user with that Document Identifier");
        }

        if (user.getDocumentValue().isEmpty()) {
            Boolean isDocumentValid = validateDocumentIdentifier(DocumentType.valueOf(newInfo.getDocumentType()), newInfo.getDocumentValue());
            user.setPendingApprove(!isDocumentValid);
        }

        newInfo.getAbilities().forEach(abilitiesService::addAbility);
        newInfo.getEducationalHistories().forEach(educationalHistory ->
                educationalHistory.getAbilities().forEach(abilitiesService::addAbility));
        newInfo.getWorkHistories().forEach(workHistory ->
                workHistory.getAbilities().forEach(abilitiesService::addAbility));

        user.setFirstName(newInfo.getFirstName());
        user.setLastName(newInfo.getLastName());
        user.setValidatedMail((user.getEmail().equals(newEmail)));
        user.setEmail(newEmail);
        user.setDocumentType(DocumentType.valueOf(newInfo.getDocumentType()));
        user.setDocumentValue(newInfo.getDocumentValue());
        user.setPicture(newInfo.getPicture());
        user.setDateOfBirth(newInfo.getDateOfBirth());
        user.setPhone(newInfo.getPhone());
        user.setNationality(newInfo.getNationality());
        user.setLivesAbroad(newInfo.getLivesAbroad());
        user.setWorkHistories(abilitiesMapper.mapToWorkHistoryList(newInfo.getWorkHistories()));
        user.setEducationalHistories(abilitiesMapper.mapToEducationalHistoryList(newInfo.getEducationalHistories()));
        user.setAbilities(abilitiesMapper.mapAbilities(newInfo.getAbilities()));
        user.setUrlUserLinkedIn(newInfo.getUrlUserLinkedIn());

        user.getWorkHistories().forEach(workHistory -> {
            try {
                companiesService.addCompany(workHistory.getEmployerName());
            } catch (IOException e) {
                throw new RuntimeException("Error adding company");
            }
        });

        user.getAbilities().forEach(ability -> abilitiesService.addAbility(ability.getAbility()));

        var updatedUser = userRepository.save(user);
        return userMapper.mapToUserResponseDTO(updatedUser);
    }

    @Override
    public void updatePassword(String email, String newPassword) {
        var user = userRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException("User not found"));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    @Override
    public AdminUserResponseDTO createAdminUser(CreateAdminUserDTO adminUserDTO){
        var encodedPassword = passwordEncoder.encode(adminUserDTO.getPassword());

        User user = new User(adminUserDTO.getFirstName(),
                adminUserDTO.getLastName(),
                adminUserDTO.getEmail(),
                encodedPassword,
                true);

        user.setValidatedMail(true);
        user.setValidatedDocumentIdentifier(true);
        user.setPicture("");
        user.setWorkHistories(new ArrayList<>());
        user.setEducationalHistories(new ArrayList<>());
        user.setAbilities(new HashSet<>());
        var admin = userRepository.save(user);

        return mapper.map(admin, AdminUserResponseDTO.class);
    }

    @Override
    public void deleteAdminUser(String userId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!user.getAdmin()){
            throw new UserUnauthorizedException("User is not an admin");
        }

        userRepository.delete(user);
    }

    public VerifyAccountExistenceResponse verifyExistence(String email, DocumentIdentifier documentIdentifier){
        var userMailExists = userRepository.findByEmail(email);
        var userDniExists = userRepository.findByDocumentTypeAndDocumentValue(documentIdentifier.getType(),documentIdentifier.getNumber());
        return new VerifyAccountExistenceResponse(userMailExists.isEmpty(), userDniExists.isEmpty());
    }

    @Override
    public boolean currentUserIsAdmin() {
        var currentUser = getCurrentUserDTO();

        return currentUser.getAdmin();
    }

    @Override
    public LoginResponseDTO updateValidation(String email) {
        var user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setValidatedMail(true);

        Boolean isDocumentValid = validateDocumentIdentifier(user.getDocumentType(), user.getDocumentValue());
        user.setPendingApprove(!isDocumentValid);

        userRepository.save(user);
        return loginResponseFactory.createLoginResponse(user);
    }

    @Override
    public List<AdminUserResponseDTO> getAdminUsers() {
        var adminUsers = userRepository.findAllByAdmin(true);
        return adminUsers.stream()
                .map(user -> mapper.map(user, AdminUserResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<UserResponseDTO> getAllGraduates() {
        var users = userRepository.findAllByAdmin(false);
        return users.stream()
                .map(userMapper::mapToUserResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public User findById(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    public Boolean validateDocumentIdentifier(DocumentType type,String valueDoc){
        return validatedIDRepository.existsByTypeAndNumber(type, valueDoc);
    }

    public Boolean validatePendingUser(DocumentType documentType, String documentValue) {
        return userRepository.findAllByPendingApprove(true)
                .stream()
                .noneMatch(user -> documentType.equals(user.getDocumentType()) && documentValue.equals(user.getDocumentValue()));
    }

    @Override
    public List<UserResponseDTO> getPendingUsers() {
        var users = userRepository.findAllByPendingApprove(true);
        return users.stream()
                .map(userMapper::mapToUserResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO approveUser(String userId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        if(!user.getPendingApprove()) {
            throw new UserIsAlreadyApproveException("User is already approved");
        }

        user.setPendingApprove(false);
        var userCreated = userRepository.save(user);

        var loginResponse = loginResponseFactory.createLoginResponse(user);
        emailService.sendUserValidationDocumentEmail(user.getEmail(), user.getFullName(), loginResponse.getToken());

        return userMapper.mapToUserResponseDTO(userCreated);
    }

    @Override
    public void rejectUser(String userId, String rejectionReason) {
        var user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        emailService.sendUserRejectedEmail(user.getEmail(), user.getFullName(), rejectionReason);

        userRepository.delete(user);
    }

    @Override
    public CredentialResponseDTO getCredential(String userId,String university) {
        var user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));
        CredentialResponseDTO credentialResponseDTO = new CredentialResponseDTO();
        credentialResponseDTO.setFirstName(user.getFirstName());
        credentialResponseDTO.setLastName(user.getLastName());
        credentialResponseDTO.setDocumentType(user.getDocumentType().toString());
        credentialResponseDTO.setDocumentValue(user.getDocumentValue());
        credentialResponseDTO.setImage(user.getPicture());
        credentialResponseDTO.setUniversity(university);
        EducationalHistory educationalHistory = user.getEducationalHistories().stream()
                .filter(educationalHistory1 -> educationalHistory1.getSchool().equals(university))
                .findFirst().orElseThrow(() -> new EducationHistoryNotFoundException("Education history not found"));
        credentialResponseDTO.setCareer(educationalHistory.getAreaOfStudy());
        credentialResponseDTO.setDayOfGraduated(educationalHistory.getEndDate());
        Optional<CredentialToken> credentialToken = validatedCredentialRepository.findByUserId(userId);
        if(credentialToken.isPresent()) {
            credentialResponseDTO.setToken(credentialToken.get().getToken());
        }
        else {
            String token = validateCredentialTokenService.createTokenCredential(userId);
            credentialResponseDTO.setToken(token);
        }
        // Generate QR code
        String qrCodeText = frontAppUri + "/validate/credential/"+credentialResponseDTO.getToken();
        try {
            String qrCodeImage = QRCodeGenerator.generateQRCodeImage(qrCodeText, 200, 200);
            credentialResponseDTO.setQrCodeImage(qrCodeImage);
        } catch (WriterException | IOException e) {
            throw new FailToGenerateQRException("Error generating QR code");
        }

        return credentialResponseDTO;

    }

    @Override
    public void updateUniversityGraduations(String oldUniversity, String newUniversity) {
        if (oldUniversity.isEmpty()) return;
        var graduates = userRepository.findAllByAdmin(false);
        graduates.forEach(graduate -> {
            var educationalHistories = graduate.getEducationalHistories();
            educationalHistories.stream()
                    .filter(x -> x.getSchool().equals(oldUniversity)).findFirst()
                    .ifPresent(graduation -> graduation.setSchool(newUniversity));
        });
        userRepository.saveAll(graduates);
    }

    @Override
    public void updateUser(User user) {
        userRepository.save(user);
    }

    @Override
    public void createExampleGraduates() {
        RandomGeneratorHelper randomHelper = new RandomGeneratorHelper();
        Random generator = new Random();
        List<User> users = new ArrayList<>();

        var firstNames = new String[] { "Martín", "Lucas", "Joaquín", "Santiago", "Matías", "Agustín", "Federico", "Tomás", "Nicolás", "Franco", "Juan", "Facundo", "Lautaro", "Iván", "Gonzalo", "Emiliano", "Nahuel", "Leandro", "Bruno", "Maximiliano" };
        var lastNames = new String[] { "Fernández", "Martínez", "González", "Pérez", "Rodríguez", "Gómez", "López", "Díaz", "Sosa", "Álvarez", "Romero", "Torres", "Ruiz", "Ramírez", "Flores", "Acosta", "Benítez", "Molina", "Silva", "Castro" };
        var abilitiesIT = new String[] { "DevOps", "CI/CD (Integración y entrega continua)", "Administración de sistemas (Linux)", "Administración de sistemas (Windows)", "Administración de bases de datos en la nube", "Programación en Java", "Programación en React", "Programación en Python", "Ingeniería de calidad de software", "Desarrollo Full Stack", "Orquestación de contenedores (Kubernetes)", "AWS (Amazon Web Services)", "Google Cloud Platform", "Manejo de bases de datos relacionales (SQL)", "Manejo de bases de datos NoSQL", "Arquitectura de microservicios", "Automatización de procesos", "GitHub", "Programación en .NET", "Networking en la nube" };
        var abilitiesCivil = new String[] { "Análisis financiero de proyectos de construcción", "Diseño estructural", "Gestión de proyectos de infraestructura pública", "Ingeniería estructural", "Planificación de obras civiles", "Control de calidad en la construcción", "Supervisión de obras", "Evaluación de impacto ambiental", "Construcción sostenible", "Gestión de licencias de construcción" };
        var abilitiesIndustrial = new String[] { "Gestión de la calidad total (TQM)", "Optimización de procesos", "Lean manufacturing en ingeniería", "Gestión de proyectos de construcción", "Mantenimiento predictivo", "Ingeniería de procesos de alimentos", "Control de calidad en manufactura", "Programación de PLC", "Simulación de líneas de producción", "Logística y distribución" };
        var companies = new String[] { "Mercado Libre", "Globant", "Atlassian", "Cisco", "Google", "Hitachi", "IBM", "Uber", "Accenture", "JP Morgan" };

        var jobTitlesIT_Operativo = new String[] { "Administrador de Redes", "Analista de Seguridad Informática", "Desarrollador de Software", "Ingeniero de Seguridad en Redes", "Ingeniero DevOps", "Analista de Ciberseguridad", "Ingeniero de Datos", "Desarrollador Fullstack", "Ingeniero de Infraestructura", "Programador Backend" };
        var jobTitlesIT_Liderazgo = new String[] { "Líder Técnico", "Líder de Desarrollo de Software", "Scrum Master", "Arquitecto de Software", "Jefe de Seguridad de la Información" };
        var jobTitlesIT_Gerencial = new String[] { "Gerente de Desarrollo de Software", "Gerente de Ciberseguridad", "Gerente de Proyectos IT" };
        var jobTitlesIT_Directivo = new String[] { "Chief Technology Officer (CTO)" };

        var jobTitlesCivil_Operativo = new String[] { "Analista en Sostenibilidad Urbana", "Urbanista", "Especialista en Construcción Urbana", "Especialista en Diseño Urbano", "Especialista en Infraestructuras Urbanas", "Especialista en Planificación Territorial", "Operario", "Técnico en Gestión de Espacios Públicos", "Técnico en Instalaciones Eléctricas", "Técnico en Obras Civiles" };
        var jobTitlesCivil_Liderazgo = new String[] { "Coordinador de Infraestructuras Urbanas", "Coordinador de Proyectos Urbanos", "Jefe de Obras Civiles", "Jefe de Proyectos Urbanísticos", "Supervisor de Construcción" };
        var jobTitlesCivil_Gerencial = new String[] { "Gerente de Construcción", "Gerente de Obras Civiles", "Gerente de Proyectos Urbanos" };
        var jobTitlesCivil_Directivo = new String[] { "Vicepresidente de Obras Civiles" };

        var jobTitlesIndustrial_Operativo = new String[] { "Consultor de Procesos Industriales", "Especialista de Mantenimiento", "Especialista en Lean Manufacturing", "Inspector de Calidad", "Operador de CNC (Control Numérico Computarizado)", "Operador de Maquinaria Industrial", "Operario de Producción", "Técnico de Mantenimiento", "Técnico en Control de Calidad", "Técnico en Automatización" };
        var jobTitlesIndustrial_Liderazgo = new String[] { "Coordinador de Producción", "Jefe de Mantenimiento", "Jefe de Planta de Procesos Industriales", "Líder de Proyectos Industriales", "Supervisor de Calidad" };
        var jobTitlesIndustrial_Gerencial = new String[] { "Gerente de Operaciones", "Gerente de Planta", "Gerente de Calidad" };
        var jobTitlesIndustrial_Directivo = new String[] { "Director de Innovación Tecnológica" };

        for(int i=0; i<50; i++) {
            var firstName = randomHelper.getRandomStringsFromArray(firstNames, 1)[0];
            var lastName = randomHelper.getRandomStringsFromArray(lastNames, 1)[0];
            var birthdate = randomHelper.generateRandomLocalDateBetweenStringDates("1990-01-01", "2000-12-31");
            var graduationStartDate = randomHelper.generateRandomLocalDateBetweenLocalDates(birthdate.plusYears(18), birthdate.plusYears(22));
            var graduationEndDate = randomHelper.generateRandomLocalDateBetweenLocalDates(graduationStartDate.plusYears(5), graduationStartDate.plusYears(10));

            var abilities = i < 30 ? new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(abilitiesIT, 3))) :
                            i < 40 ? new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(abilitiesCivil, 3))) :
                            new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(abilitiesIndustrial, 3)));

            List<EducationalHistoryDTO> educational = Arrays.asList(
                new EducationalHistoryDTO(null, "Universitario", "Universidad Tecnológica Nacional", graduationStartDate, graduationEndDate, Country.Argentina, i < 30 ? "Ingeniería en Sistemas de Información" : i < 40 ? "Ingeniería Civil" : "Ingeniería Industrial", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 3)))),
                generator.nextInt(1, 11) > 8 ? new EducationalHistoryDTO(ObjectId.get(),  "Posgrado", "MIT", graduationEndDate.plusYears(1), graduationEndDate.plusMonths(18), generator.nextInt(1, 11) > 8 ? Country.EstadosUnidos : Country.Argentina, generator.nextInt(1, 4) < 2 ? "Inteligencia artificial" : generator.nextBoolean() ? "Big data" : "Blockchain", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 3))))
                                        : new EducationalHistoryDTO(ObjectId.get(),  "Secundario", "Escuela N°15", birthdate.plusYears(12), birthdate.plusYears(17), Country.Argentina, "Estudios secundarios obligatorios", new HashSet<>()));

            List<WorkHistoryDTO> works = new ArrayList<>();
            var firstJobStartDate = randomHelper.generateRandomLocalDateBetweenLocalDates(graduationStartDate, graduationEndDate);
            var firstJobEndDate = randomHelper.generateRandomLocalDateBetweenLocalDates(firstJobStartDate.plusYears(1), firstJobStartDate.plusYears(3));
            works.add(new WorkHistoryDTO(ObjectId.get(), randomHelper.getRandomStringsFromArray(companies, 1)[0], randomHelper.getRandomStringsFromArray(i < 30 ? jobTitlesIT_Operativo : i < 40 ? jobTitlesCivil_Operativo : jobTitlesIndustrial_Operativo, 1)[0], firstJobStartDate, firstJobEndDate, false, generator.nextInt(1, 11) > 8 ? Country.EstadosUnidos : Country.Argentina, "responsabilidades", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 1)))));
            if (generator.nextInt(1, 11) > 6) {
                var secondJobStartDate = randomHelper.generateRandomLocalDateBetweenLocalDates(firstJobEndDate, firstJobEndDate.plusYears(1));
                var secondJobEndDate = randomHelper.generateRandomLocalDateBetweenLocalDates(secondJobStartDate.plusYears(1), secondJobStartDate.plusYears(3));
                works.add(new WorkHistoryDTO(ObjectId.get(), randomHelper.getRandomStringsFromArray(companies, 1)[0], randomHelper.getRandomStringsFromArray(i < 30 ? jobTitlesIT_Liderazgo : i < 40 ? jobTitlesCivil_Liderazgo : jobTitlesIndustrial_Liderazgo, 1)[0], secondJobStartDate, secondJobEndDate, false, generator.nextInt(1, 11) > 8 ? Country.EstadosUnidos : Country.Argentina, "responsabilidades", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 1)))));
                if (generator.nextInt(1, 11) > 7) {
                    var thirdJobStartDate = randomHelper.generateRandomLocalDateBetweenLocalDates(secondJobEndDate, secondJobEndDate.plusYears(1));
                    var thirdJobEndDate = randomHelper.generateRandomLocalDateBetweenLocalDates(thirdJobStartDate.plusYears(1), thirdJobStartDate.plusYears(3));
                    works.add(new WorkHistoryDTO(ObjectId.get(), randomHelper.getRandomStringsFromArray(companies, 1)[0], randomHelper.getRandomStringsFromArray(i < 30 ? jobTitlesIT_Gerencial : i < 40 ? jobTitlesCivil_Gerencial : jobTitlesIndustrial_Gerencial, 1)[0], thirdJobStartDate, thirdJobEndDate, false, generator.nextInt(1, 11) > 8 ? Country.EstadosUnidos : Country.Argentina, "responsabilidades", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 1)))));
                    if (generator.nextInt(1, 11) > 7) {
                        var fourthJobStartDate = randomHelper.generateRandomLocalDateBetweenLocalDates(thirdJobEndDate, thirdJobEndDate.plusYears(1));
                        var fourthJobEndDate = randomHelper.generateRandomLocalDateBetweenLocalDates(fourthJobStartDate.plusYears(1), fourthJobStartDate.plusYears(3));
                        works.add(new WorkHistoryDTO(ObjectId.get(), randomHelper.getRandomStringsFromArray(companies, 1)[0], randomHelper.getRandomStringsFromArray(i < 30 ? jobTitlesIT_Directivo : i < 40 ? jobTitlesCivil_Directivo : jobTitlesIndustrial_Directivo, 1)[0], fourthJobStartDate, fourthJobEndDate, false, generator.nextInt(1, 11) > 8 ? Country.EstadosUnidos : Country.Argentina, "responsabilidades", new HashSet<>(Arrays.asList(randomHelper.getRandomStringsFromArray(i < 30 ? abilitiesIT : i < 40 ? abilitiesCivil : abilitiesIndustrial, 1)))));
                    }
                }
            }
            if (generator.nextInt(1, 11) < 10) {
                var lastJob = works.getLast();
                lastJob.setCurrentJob(true);
                lastJob.setEndDate(null);

                if (generator.nextInt(1, 11) > 9) {
                    lastJob.setEmployerName(generator.nextBoolean() ? "Freelancer" : "Emprendedor");
                }

                works.removeLast();
                works.add(lastJob);
            }

            var dto = new RegisterUserDTO(firstName, lastName, (firstName + lastName + i + "@gmail.com").toLowerCase(), "password", "DNI", String.valueOf(generator.nextInt(10000000, 99999999)),
                "", birthdate, "541111111111", Country.Argentina, generator.nextInt(1, 11) > 8, abilities, educational, works, "www.linkedin.com/exampleGraduate");

            User user = mapper.map(dto, User.class);
            user.setAdmin(false);
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setAbilities(abilitiesMapper.mapAbilities(dto.getAbilities()));
            user.setWorkHistories(abilitiesMapper.mapToWorkHistoryList(dto.getWorkHistories()));
            user.setEducationalHistories(abilitiesMapper.mapToEducationalHistoryList(dto.getEducationalHistories()));
            user.setValidatedMail(true);
            user.setPendingApprove(false);

            users.add(user);
        }

        userRepository.saveAll(users);
    }
}
