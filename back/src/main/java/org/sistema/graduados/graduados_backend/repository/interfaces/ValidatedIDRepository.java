package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ValidatedIDRepository extends MongoRepository<DocumentIdentifier,String> {
    Boolean findByTypeAndNumber(DocumentType type, String number);
    Boolean existsByTypeAndNumber(DocumentType type, String number);
}
