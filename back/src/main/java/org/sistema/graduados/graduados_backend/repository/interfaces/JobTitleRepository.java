package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobTitleRepository extends MongoRepository<JobTitle, ObjectId> {
    List<JobTitle> findAllByResponsibilityLevel(Responsibility responsibility);
    JobTitle findFirstByPosition(String position);
}