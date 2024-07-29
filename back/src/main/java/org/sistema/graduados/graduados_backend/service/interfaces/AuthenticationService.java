package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.model.User;

public interface AuthenticationService {
    User authenticate(LoginUserDTO loginUserDTO);
}
