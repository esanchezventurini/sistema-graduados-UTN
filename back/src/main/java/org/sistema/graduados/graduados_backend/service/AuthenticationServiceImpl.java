package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.CreateUserTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AuthenticationService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final ValidateUserTokenService validateUserTokenService;
    private final CreateUserTokenRepository tokenRepository;

    public AuthenticationServiceImpl(AuthenticationManager authenticationManager,
                                     UserRepository userRepository,
                                     ValidateUserTokenService validateUserTokenService,
                                     CreateUserTokenRepository tokenRepository) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.validateUserTokenService = validateUserTokenService;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public User authenticate(LoginUserDTO loginUserDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDTO.getEmail(),
                        loginUserDTO.getPassword()
                )
        );

        var user = userRepository.findByEmail(loginUserDTO.getEmail())
                .orElseThrow();

        if(!user.isValidatedMail()){
            var resetToken = tokenRepository.findFirstByEmailOrderByExpiryDateDesc(user.getEmail());
            validateUserTokenService.resendMailIfTokenExpired(resetToken);
        }

        return user;
    }
}
