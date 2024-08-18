package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.Tokens.ValidateUserToken;

import java.util.Optional;

public interface ValidateUserTokenService {
    void createUserValidationToken(String email);
    boolean validateToken(String email, String token);
    void invalidateToken(String email, String token);
    String obtainEmail(String token);
    ValidateUserToken resendMailIfTokenExpired(Optional<ValidateUserToken> token);
}
