package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.service.interfaces.BlacklistService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class BlacklistServiceImpl implements BlacklistService {
    private final RedisTemplate<String, String> redisTemplate;

    public BlacklistServiceImpl(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void addToBlacklist(String token) {
        token = token.replace("Bearer ", "");
        var duration = Long.parseLong(System.getenv("JWT_EXPIRATION"));
        redisTemplate.opsForValue().set(token, token, Duration.ofMillis(duration));
    }

    @Override
    public boolean isInBlacklist(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(token));
    }
}
