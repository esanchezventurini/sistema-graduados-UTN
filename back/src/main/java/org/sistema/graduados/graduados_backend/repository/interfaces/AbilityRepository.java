package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AbilityRepository extends MongoRepository<Ability, ObjectId> {

    List<Ability> findAllByResponsibilityLevel(Responsibility responsibility);
}