package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Tokens.ValidateUserToken;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface CreateUserTokenRepository extends MongoRepository<ValidateUserToken,String> {
    Optional<ValidateUserToken> findFirstByEmailOrderByExpiryDateDesc(String email);
    Optional<ValidateUserToken> findFirstByEmailAndTokenOrderByExpiryDateDesc(String email, String token);
    Optional<ValidateUserToken> findFirstByTokenOrderByExpiryDateDesc(String token);
}
