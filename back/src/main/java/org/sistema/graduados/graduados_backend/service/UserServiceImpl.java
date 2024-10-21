package org.sistema.graduados.graduados_backend.service;

import com.google.zxing.WriterException;
import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.CredentialResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.exception.Post.UserUnauthorizedException;
import org.sistema.graduados.graduados_backend.exception.QR.FailToGenerateQRException;
import org.sistema.graduados.graduados_backend.exception.User.EducationHistoryNotFoundException;
import org.sistema.graduados.graduados_backend.exception.User.UserAlreadyExistsException;
import org.sistema.graduados.graduados_backend.exception.User.UserIsAlreadyApproveException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Tokens.CredentialToken;
import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedIDRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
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
                           UserMapper userMapper, CompaniesService companiesService) {
        this.userRepository = userRepository;
        this.loginResponseFactory = loginResponseFactory;
        this.companiesService = companiesService;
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
}
