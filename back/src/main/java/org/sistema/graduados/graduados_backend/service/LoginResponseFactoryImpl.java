package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.service.interfaces.LoginResponseFactory;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class LoginResponseFactoryImpl implements LoginResponseFactory {
    private final JwtService jwtService;

    @Override
    public LoginResponseDTO createLoginResponse(User authenticatedUser) {
        String jwtToken = jwtService.generateToken(authenticatedUser);

        return new LoginResponseDTO(jwtToken,
                authenticatedUser.getPicture(),
                authenticatedUser.getFullName(),
                jwtService.getExpirationTime(),
                authenticatedUser.isValidatedMail(),
                !authenticatedUser.getPendingApprove());
    }
}
