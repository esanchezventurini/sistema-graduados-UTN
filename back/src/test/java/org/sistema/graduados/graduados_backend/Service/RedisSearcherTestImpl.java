package org.sistema.graduados.graduados_backend.Service;

import org.sistema.graduados.graduados_backend.service.interfaces.RedisSearcher;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("test")
public class RedisSearcherTestImpl implements RedisSearcher {
    @Override
    public List<String> searchAbilities(String prefix, Boolean startsWith) {
        // Return a mock list or an empty list for testing purposes
        return List.of();
    }

    @Override
    public List<String> searchJobTitles(String prefix, Boolean startsWith) {
        // Return a mock list or an empty list for testing purposes
        return List.of();
    }

    @Override
    public List<String> searchCompanies(String prefix, Boolean startsWith) {
        return List.of();
    }

    @Override
    public void updateSetToRedisCompanies() {
        // Do nothing
    }

    @Override
    public void updateSetToRedisAbilities() {
        // Do nothing
    }
}
