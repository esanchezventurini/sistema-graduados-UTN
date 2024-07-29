package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.LoginUserDTO;
import org.sistema.graduados.graduados_backend.dto.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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
    private final AuthenticationManager authenticationManager;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           AuthenticationManager authenticationManager,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.mapper = new ModelMapper();
        this.authenticationManager = authenticationManager;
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
    public UserResponseDTO getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

        return mapper.map(currentUser, UserResponseDTO.class);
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
        var userCreated = userRepository.save(user);
        return mapper.map(userCreated, UserResponseDTO.class);
    }

    @Override
    public User authenticate(LoginUserDTO loginUserDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDTO.getEmail(),
                        loginUserDTO.getPassword()
                )
        );

        return userRepository.findByEmail(loginUserDTO.getEmail())
                .orElseThrow();
    }

    @Override
    public void updatePassword(String email, String newPassword) {
        var user = userRepository.findByEmail(email).orElseThrow();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    public void createAdminUser(String email, String password){
        User user = new User("admin","admin",null, email, null,
                null,null, null, Country.Argentina, false,
                new ArrayList<>(), new ArrayList<>());
        user.setPassword(passwordEncoder.encode(password));
        user.setAdmin(true);
        userRepository.save(user);
    }

    public VerifyAccountExistenceResponse verifyExistence(String email, String dni){
        var userMailExists = userRepository.findByEmail(email);
        var userDniExists = userRepository.findByDni(dni);
        return new VerifyAccountExistenceResponse(userMailExists.isEmpty(), userDniExists.isEmpty());
    }
}
