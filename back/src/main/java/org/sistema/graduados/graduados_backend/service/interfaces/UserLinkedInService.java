package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.UserLinkedInProfile;
import org.springframework.stereotype.Service;

@Service
public interface UserLinkedInService {
    UserLinkedInProfile getLinkedInUser(String code);
}
