package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Companies.Companies;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface CompaniesRepository extends MongoRepository<Companies, ObjectId> {
   Boolean findByName(String name);
}
