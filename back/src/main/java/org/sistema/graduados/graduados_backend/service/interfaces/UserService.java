package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserResponseDTO> getUsers();
    UserResponseDTO getCurrentUser();
    UserResponseDTO createUser(RegisterUserDTO userCreateDTO);
    User authenticate(LoginUserDTO loginUserDTO);
    void updatePassword(String email, String newPassword);
}
