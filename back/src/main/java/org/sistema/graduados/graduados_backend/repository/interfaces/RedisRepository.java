package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.springframework.data.redis.core.RedisOperations;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface RedisRepository extends RedisOperations<String, String> {
    Set<String> findStartsWith(String prefix);
}