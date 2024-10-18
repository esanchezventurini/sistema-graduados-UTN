package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.CreateUserTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AuthenticationService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final ValidateUserTokenService validateUserTokenService;
    private final CreateUserTokenRepository tokenRepository;

    @Override
    public User authenticate(LoginUserDTO loginUserDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDTO.getEmail().toLowerCase(),
                        loginUserDTO.getPassword()
                )
        );
        var user = userRepository.findByEmail(loginUserDTO.getEmail().toLowerCase())
                .orElseThrow(() -> new UserNotFoundException("User with email " + loginUserDTO.getEmail() + " not found"));
        if(!user.isValidatedMail()){
            var resetToken = tokenRepository.findFirstByEmailOrderByExpiryDateDesc(user.getEmail());
            validateUserTokenService.resendMailIfTokenExpired(resetToken);
        }
        return user;
    }
}
