package org.sistema.graduados.graduados_backend.service.interfaces;

import java.util.List;


public interface RedisSearcher {
    List<String> searchAbilities(String prefix, Boolean startsWith);
    List<String> searchJobTitles(String prefix, Boolean startsWith);
    List<String> searchCompanies(String prefix, Boolean startsWith);
    void updateSetToRedisCompanies();
    void updateSetToRedisAbilities();
}
