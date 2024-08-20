package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.service.interfaces.LoginResponseFactory;
import org.springframework.stereotype.Service;

@Service
public class LoginResponseFactoryImpl implements LoginResponseFactory {
    private final JwtService jwtService;

    public LoginResponseFactoryImpl(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponseDTO createLoginResponse(User authenticatedUser) {
        String jwtToken = jwtService.generateToken(authenticatedUser);

        return new LoginResponseDTO(jwtToken,
                jwtService.getExpirationTime(),
                authenticatedUser.getPicture(),
                authenticatedUser.getFullName(),
                authenticatedUser.isValidatedMail());
    }
}
