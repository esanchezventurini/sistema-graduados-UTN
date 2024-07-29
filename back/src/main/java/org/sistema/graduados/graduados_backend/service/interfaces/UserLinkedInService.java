package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.linkedIn.UserLinkedInResponseDTO;
import org.springframework.stereotype.Service;

@Service
public interface UserLinkedInService {
    UserLinkedInResponseDTO getLinkedInUser(String code);
}
