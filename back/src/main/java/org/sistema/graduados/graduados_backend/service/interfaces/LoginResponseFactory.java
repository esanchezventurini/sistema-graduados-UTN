package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;

public interface LoginResponseFactory {
    LoginResponseDTO createLoginResponse(User authenticatedUser);
}
