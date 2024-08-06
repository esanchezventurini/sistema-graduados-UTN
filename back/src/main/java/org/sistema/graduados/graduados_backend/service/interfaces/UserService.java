package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserResponseDTO> getUsers();
    User getCurrentUser();
    UserResponseDTO getCurrentUserDTO();
    UserResponseDTO getUserById(String userId);
    UserResponseDTO createUser(RegisterUserDTO userCreateDTO);
    void updatePassword(String email, String newPassword);
    VerifyAccountExistenceResponse verifyExistence(String email, String dni);
    boolean currentUserIsAdmin();
    User findById(String userId);
    UserResponseDTO updateUser(UpdateUserDTO userDTO);
    void updateValidation(String email);
}
