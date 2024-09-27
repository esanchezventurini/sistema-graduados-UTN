package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppConfigRepository extends MongoRepository<AppConfig,String> {
    AppConfig findFirstByIsCurrentIsTrue();
}
