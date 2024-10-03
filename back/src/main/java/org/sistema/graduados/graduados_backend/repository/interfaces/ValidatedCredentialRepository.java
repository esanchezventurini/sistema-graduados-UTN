package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Tokens.CredentialToken;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ValidatedCredentialRepository extends MongoRepository<CredentialToken,String> {
    Optional<CredentialToken> findByUserId(String userId);
    Optional<CredentialToken> findByToken(String token);
}
