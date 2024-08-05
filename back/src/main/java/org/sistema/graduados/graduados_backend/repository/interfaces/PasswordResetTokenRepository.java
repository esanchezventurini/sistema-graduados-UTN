package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Tokens.PasswordResetToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PasswordResetTokenRepository extends MongoRepository<PasswordResetToken,String> {
    Optional<PasswordResetToken> findFirstByOrderByExpiryDateDesc(String email);
    Optional<PasswordResetToken> findFirstByEmailAndTokenOrderByExpiryDateDesc(String email, String token);
}
