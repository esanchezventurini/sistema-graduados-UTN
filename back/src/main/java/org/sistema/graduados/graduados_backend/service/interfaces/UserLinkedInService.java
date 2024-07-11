package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;

import java.util.List;

public interface UserLinkedInService {
    List<UserResponseDTO> getUsers();
}
