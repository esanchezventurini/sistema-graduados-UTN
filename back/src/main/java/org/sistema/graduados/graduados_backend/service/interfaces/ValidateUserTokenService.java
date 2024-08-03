package org.sistema.graduados.graduados_backend.service.interfaces;

public interface ValidateUserTokenService {
    void createUserValidationToken(String email);
    boolean validateToken(String email, String token);
    void invalidateToken(String email, String token);
    String obtainEmail(String token);
}
