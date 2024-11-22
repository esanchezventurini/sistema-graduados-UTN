package org.sistema.graduados.graduados_backend.Service;

import org.bson.types.ObjectId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.dto.CredentialResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.exception.User.UserAlreadyExistsException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedIDRepository;
import org.sistema.graduados.graduados_backend.service.AbilitiesMapperImpl;
import org.sistema.graduados.graduados_backend.service.UserMapperImpl;
import org.sistema.graduados.graduados_backend.service.UserServiceImpl;
import org.sistema.graduados.graduados_backend.service.ValidateCredentialTokenServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.LoginResponseFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private LoginResponseFactory loginResponseFactory;

    @Mock
    private ValidatedIDRepository validatedIDRepository;

    @Mock
    private ValidatedCredentialRepository validatedCredentialRepository;

    @Mock
    private ValidateCredentialTokenServiceImpl validateCredentialTokenService;

    @Mock
    private AbilitiesMapperImpl abilitiesMapper;

    @Mock
    private UserMapperImpl userMapper;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserServiceImpl userService;

    @InjectMocks
    private AbilitiesServiceTestImpl abilitiesServiceTest;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(userRepository, passwordEncoder, loginResponseFactory, validatedIDRepository, emailService, validatedCredentialRepository,
                validateCredentialTokenService, abilitiesMapper, userMapper,null, abilitiesServiceTest);
    }

    @Test
    public void testGetUsers() {
        User user = new User();
        user.setId(new ObjectId());
        user.setFirstName("Test");
        List<User> users = new ArrayList<>();
        users.add(user);
        when(userRepository.findAll()).thenReturn(users);

        List<UserResponseDTO> result = userService.getUsers();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(userRepository, times(1)).findAll();
    }

    @Test
    public void testGetUserById_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getUserById("userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testGetUserById_Success() {
        User user = new User();
        ObjectId objectId = new ObjectId();
        user.setId(objectId);
        user.setFirstName("Test");
        user.setEducationalHistories(new ArrayList<>());
        user.setWorkHistories(new ArrayList<>());
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        when(userMapper.mapToUserResponseDTO(user)).thenReturn(new UserResponseDTO());
        UserResponseDTO result = userService.getUserById("userId");

        assertNotNull(result);
        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testCreateUser_UserAlreadyExists() {
        RegisterUserDTO registerUserDTO = new RegisterUserDTO();
        registerUserDTO.setEmail("test@example.com");
        registerUserDTO.setDocumentType("DNI");
        registerUserDTO.setDocumentValue("12345678");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(new User()));
        when(userRepository.findByDocumentTypeAndDocumentValue(any(), anyString())).thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class, () -> userService.createUser(registerUserDTO));

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(userRepository, times(1)).findByDocumentTypeAndDocumentValue(DocumentType.DNI, "12345678");
    }

    @Test
    public void testCreateUser_Success() {
        RegisterUserDTO registerUserDTO = new RegisterUserDTO();
        registerUserDTO.setEmail("test@example.com");
        registerUserDTO.setDocumentType("DNI");
        registerUserDTO.setDocumentValue("12345678");
        registerUserDTO.setAbilities(new HashSet<>());
        registerUserDTO.setEducationalHistories(List.of());
        registerUserDTO.setWorkHistories(List.of());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByDocumentTypeAndDocumentValue(any(), anyString())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        User user = new User();
        user.setId(new ObjectId());
        when(userRepository.save(any(User.class))).thenReturn(user);

        when(userMapper.mapToUserResponseDTO(user)).thenReturn(new UserResponseDTO());
        UserResponseDTO result = userService.createUser(registerUserDTO);

        assertNotNull(result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testUpdateUser_UserAlreadyExists() {
        UpdateUserDTO updateUserDTO = new UpdateUserDTO();
        updateUserDTO.setEmail("test@example.com");
        updateUserDTO.setDocumentType("DNI");
        updateUserDTO.setDocumentValue("12345678");
        User currentUser = new User();
        currentUser.setEmail("current@example.com");
        currentUser.setDocumentType(DocumentType.DNI);
        currentUser.setDocumentValue("87654321");
        Authentication authentication = mock(Authentication.class);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        when(authentication.getPrincipal()).thenReturn(currentUser);
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(new User()));
        when(userRepository.findByDocumentTypeAndDocumentValue(any(), anyString())).thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class, () -> userService.updateUser(updateUserDTO));

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(userRepository, times(1)).findByDocumentTypeAndDocumentValue(DocumentType.DNI, "12345678");
    }

    @Test
    public void testUpdateUser_Success() {
        UpdateUserDTO updateUserDTO = new UpdateUserDTO();
        updateUserDTO.setEmail("test@example.com");
        updateUserDTO.setDocumentType("DNI");
        updateUserDTO.setDocumentValue("12345678");
        updateUserDTO.setAbilities(new HashSet<>());
        updateUserDTO.setEducationalHistories(List.of());
        updateUserDTO.setWorkHistories(List.of());
        User currentUser = new User();
        currentUser.setEmail("current@example.com");
        currentUser.setDocumentType(DocumentType.DNI);
        currentUser.setDocumentValue("87654321");
        Authentication authentication = mock(Authentication.class);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        when(authentication.getPrincipal()).thenReturn(currentUser);
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByDocumentTypeAndDocumentValue(any(), anyString())).thenReturn(Optional.empty());
        User user = new User();
        user.setId(new ObjectId());
        when(userRepository.save(any(User.class))).thenReturn(user);

        when(userMapper.mapToUserResponseDTO(user)).thenReturn(new UserResponseDTO());
        UserResponseDTO result = userService.updateUser(updateUserDTO);

        assertNotNull(result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testUpdatePassword_UserNotFound() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.updatePassword("test@example.com", "newPassword"));

        verify(userRepository, times(1)).findByEmail("test@example.com");
    }

    @Test
    public void testUpdatePassword_Success() {
        User user = new User();
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");

        userService.updatePassword("test@example.com", "newPassword");

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(userRepository, times(1)).save(user);
    }

    @Test
    public void testCreateAdminUser() {
        CreateAdminUserDTO createAdminUserDTO = new CreateAdminUserDTO();
        createAdminUserDTO.setEmail("admin@example.com");
        createAdminUserDTO.setPassword("password");
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(new User());

        AdminUserResponseDTO result = userService.createAdminUser(createAdminUserDTO);

        assertNotNull(result);
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    public void testDeleteAdminUser_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.deleteAdminUser("userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testDeleteAdminUser_Success() {
        User user = new User();
        user.setAdmin(true);
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        doNothing().when(userRepository).delete(any(User.class));

        userService.deleteAdminUser("userId");

        verify(userRepository, times(1)).findById("userId");
        verify(userRepository, times(1)).delete(user);
    }

    @Test
    public void testVerifyExistence() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        when(userRepository.findByDocumentTypeAndDocumentValue(any(), anyString())).thenReturn(Optional.empty());

        VerifyAccountExistenceResponse result = userService.verifyExistence("test@example.com", new DocumentIdentifier(DocumentType.DNI, "12345678"));

        assertNotNull(result);
        assertTrue(result.getEmailAvailable());
        assertTrue(result.getDniAvailable());
    }

    @Test
    public void testCurrentUserIsAdmin() {
        User user = new User();
        user.setId(new ObjectId());
        user.setAdmin(true);
        Authentication authentication = mock(Authentication.class);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        when(authentication.getPrincipal()).thenReturn(user);
        UserResponseDTO userResponseDTO = new UserResponseDTO();
        userResponseDTO.setAdmin(true);
        when(userMapper.mapToUserResponseDTO(user)).thenReturn(userResponseDTO);

        boolean result = userService.currentUserIsAdmin();

        assertTrue(result);
    }

    @Test
    public void testUpdateValidation_UserNotFound() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.updateValidation("test@example.com"));

        verify(userRepository, times(1)).findByEmail("test@example.com");
    }

    @Test
    public void testUpdateValidation_Success() {
        User user = new User();
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        when(loginResponseFactory.createLoginResponse(any(User.class))).thenReturn(new LoginResponseDTO());

        LoginResponseDTO result = userService.updateValidation("test@example.com");

        assertNotNull(result);
        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(userRepository, times(1)).save(user);
    }

    @Test
    public void testGetAdminUsers() {
        List<User> adminUsers = List.of(new User());
        when(userRepository.findAllByAdmin(anyBoolean())).thenReturn(adminUsers);

        List<AdminUserResponseDTO> result = userService.getAdminUsers();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(userRepository, times(1)).findAllByAdmin(true);
    }

    @Test
    public void testGetAllGraduates() {
        User user = new User();
        user.setId(new ObjectId());
        List<User> graduates = List.of(user);
        when(userRepository.findAllByAdmin(anyBoolean())).thenReturn(graduates);

        List<UserResponseDTO> result = userService.getAllGraduates();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(userRepository, times(1)).findAllByAdmin(false);
    }

    @Test
    public void testFindById_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.findById("userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testFindById_Success() {
        User user = new User();
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));

        User result = userService.findById("userId");

        assertNotNull(result);
        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testValidateDocumentIdentifier() {
        when(validatedIDRepository.existsByTypeAndNumber(any(), anyString())).thenReturn(true);

        Boolean result = userService.validateDocumentIdentifier(DocumentType.DNI, "12345678");

        assertTrue(result);
        verify(validatedIDRepository, times(1)).existsByTypeAndNumber(DocumentType.DNI, "12345678");
    }

    @Test
    public void testValidatePendingUser() {
        User user = new User();
        user.setPendingApprove(true);
        user.setDocumentValue("12345678");
        user.setDocumentType(DocumentType.DNI);
        List<User> pendingUsers = List.of(user);
        when(userRepository.findAllByPendingApprove(anyBoolean())).thenReturn(pendingUsers);

        Boolean result = userService.validatePendingUser(DocumentType.DNI, "12345678");

        assertFalse(result);
        verify(userRepository, times(1)).findAllByPendingApprove(true);
    }

    @Test
    public void testGetPendingUsers() {
        User user = new User();
        user.setId(new ObjectId());
        List<User> pendingUsers = List.of(user);
        when(userRepository.findAllByPendingApprove(anyBoolean())).thenReturn(pendingUsers);

        List<UserResponseDTO> result = userService.getPendingUsers();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(userRepository, times(1)).findAllByPendingApprove(true);
    }

    @Test
    public void testApproveUser_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.approveUser("userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testApproveUser_Success() {
        User user = new User();
        ObjectId objectId = new ObjectId();
        user.setId(objectId);
        user.setEmail("Test");
        user.setFirstName("Test");
        user.setLastName("Test");
        user.setPendingApprove(true);
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenReturn(user);
        LoginResponseDTO loginResponseDTO = new LoginResponseDTO();
        loginResponseDTO.setToken("token");
        when(loginResponseFactory.createLoginResponse(user)).thenReturn(loginResponseDTO);

        when(userMapper.mapToUserResponseDTO(user)).thenReturn(new UserResponseDTO());
        UserResponseDTO result = userService.approveUser("userId");

        assertNotNull(result);
        verify(userRepository, times(1)).findById("userId");
        verify(userRepository, times(1)).save(user);
        verify(emailService, times(1)).sendUserValidationDocumentEmail(eq("Test"),
                eq("Test Test"), eq("token"));
    }

    @Test
    public void testRejectUser_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.rejectUser("userId", "Rejection Reason"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testRejectUser_Success() {
        User user = new User();
        user.setEmail("Test");
        user.setFirstName("Test");
        user.setLastName("Test");
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        doNothing().when(userRepository).delete(any(User.class));

        userService.rejectUser("userId", "Rejection Reason");

        verify(userRepository, times(1)).findById("userId");
        verify(userRepository, times(1)).delete(user);
        verify(emailService, times(1)).sendUserRejectedEmail(eq("Test"),
              eq("Test Test"), eq("Rejection Reason"));
    }

    @Test
    public void testGetCredential_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> userService.getCredential("userId", "university"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testGetCredential_Success() {
        User user = new User();
        user.setDocumentType(DocumentType.DNI);
        user.setDocumentValue("12345678");
        EducationalHistory educationalHistory = new EducationalHistory();
        educationalHistory.setSchool("university");
        user.setEducationalHistories(new ArrayList<>(List.of(educationalHistory)));
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        when(validatedCredentialRepository.findByUserId(anyString())).thenReturn(Optional.empty());
        when(validateCredentialTokenService.createTokenCredential(anyString())).thenReturn("token");

        CredentialResponseDTO result = userService.getCredential("userId", "university");

        assertNotNull(result);
        verify(userRepository, times(1)).findById("userId");
        verify(validatedCredentialRepository, times(1)).findByUserId("userId");
    }

    @Test
    public void testUpdateUser() {
        User user = new User();
        when(userRepository.save(any(User.class))).thenReturn(user);

        userService.updateUser(user);

        verify(userRepository, times(1)).save(user);
    }
}