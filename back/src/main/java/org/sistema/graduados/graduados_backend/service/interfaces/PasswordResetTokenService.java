package org.sistema.graduados.graduados_backend.service.interfaces;

public interface PasswordResetTokenService {
    void createPasswordResetToken(String email);
    boolean validateToken(String email, String token);
    void invalidateToken(String email, String token);
}
