package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AuthenticationService;
import org.sistema.graduados.graduados_backend.service.interfaces.LoginResponseFactory;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    private final PasswordEncoder passwordEncoder;
    private final LoginResponseFactory loginResponseFactory;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           LoginResponseFactory loginResponseFactory) {
        this.userRepository = userRepository;
        this.loginResponseFactory = loginResponseFactory;
        this.mapper = new ModelMapper();
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserResponseDTO> getUsers() {
        var users = userRepository.findAll();
        return users.stream()
                .map(user -> mapper.map(user, UserResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDTO getCurrentUserDTO() {
        return mapper.map(getCurrentUser(), UserResponseDTO.class);
    }

    @Override
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    @Override
    public UserResponseDTO getUserById(String userId) {
        var user = userRepository.findById(userId).orElse(null);

        return (user != null) ? mapper.map(user, UserResponseDTO.class) : null;
    }

    @Override
    public UserResponseDTO createUser(RegisterUserDTO userCreateDTO) {
        User user = mapper.map(userCreateDTO, User.class);

        var userExists = verifyExistence(user.getEmail(), user.getDni());
        if (!userExists.getEmailAvailable()) {
            throw new RuntimeException("User already exists");
        }
        if (!userExists.getDniAvailable()) {
            throw new RuntimeException("An account with this DNI already exists");
        }

        user.setPassword(passwordEncoder.encode(userCreateDTO.getPassword()));
        user.setAdmin(false);
        var userCreated = userRepository.save(user);
        return mapper.map(userCreated, UserResponseDTO.class);
    }

    @Override
    public UserResponseDTO updateUser(UpdateUserDTO newInfo) {
        var user = getCurrentUser();

        var userExists = verifyExistence(newInfo.getEmail(), newInfo.getDni());
        if (!newInfo.getEmail().equals(user.getEmail()) && !userExists.getEmailAvailable()) {
            throw new RuntimeException("There's already an user with that email");
        }
        if (!newInfo.getDni().equals(user.getDni()) && !userExists.getDniAvailable()) {
            throw new RuntimeException("There's already an user with that DNI");
        }

        user.setFirstName(newInfo.getFirstName());
        user.setLastName(newInfo.getLastName());
        user.setEmail(newInfo.getEmail());
        user.setDni(newInfo.getDni());
        user.setPicture(newInfo.getPicture());
        user.setDateOfBirth(newInfo.getDateOfBirth());
        user.setPhone(newInfo.getPhone());
        user.setNationality(newInfo.getNationality());
        user.setLivesAbroad(newInfo.getLivesAbroad());
        user.setWorkHistories(newInfo.getWorkHistories());
        user.setEducationalHistories(newInfo.getEducationalHistories());

        var updatedUser = userRepository.save(user);
        return mapper.map(updatedUser, UserResponseDTO.class);
    }

    @Override
    public void updatePassword(String email, String newPassword) {
        var user = userRepository.findByEmail(email).orElseThrow();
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

        user.setValidated(true);
        user.setPicture("");
        var admin = userRepository.save(user);

        return mapper.map(admin, AdminUserResponseDTO.class);
    }

    @Override
    public void deleteAdminUser(String userId) {
        var user = userRepository.findById(userId).orElseThrow();

        if(!user.getAdmin()){
            throw new AccessDeniedException("User is not an admin");
        }

        userRepository.delete(user);
    }

    public VerifyAccountExistenceResponse verifyExistence(String email, String dni){
        var userMailExists = userRepository.findByEmail(email);
        var userDniExists = userRepository.findByDni(dni);
        return new VerifyAccountExistenceResponse(userMailExists.isEmpty(), userDniExists.isEmpty());
    }

    @Override
    public boolean currentUserIsAdmin() {
        var currentUser = getCurrentUserDTO();

        return currentUser.isAdmin();
    }

    @Override
    public LoginResponseDTO updateValidation(String email) {
        var user = userRepository.findByEmail(email).orElseThrow();
        user.setValidated(true);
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
    public User findById(String userId) {
        return userRepository.findById(userId).orElseThrow();
    }
}
