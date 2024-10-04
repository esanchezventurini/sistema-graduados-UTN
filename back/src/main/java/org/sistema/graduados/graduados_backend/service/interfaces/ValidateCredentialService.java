package org.sistema.graduados.graduados_backend.service.interfaces;

import org.springframework.stereotype.Service;

@Service
public interface ValidateCredentialService {
    String createTokenCredential(String userId);
    boolean validateToken(String token);

}
