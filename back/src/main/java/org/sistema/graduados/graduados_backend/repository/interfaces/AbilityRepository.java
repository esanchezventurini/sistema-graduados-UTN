package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AbilityRepository extends MongoRepository<Ability, ObjectId> {
    Ability findFirstByAbility(String ability);
    Optional<Ability> findByAbility(String ability);
}
