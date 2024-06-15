package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.UserCreateDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserResponseDTO> getUsers();
    UserResponseDTO createUser(UserCreateDTO userCreateDTO);
}
