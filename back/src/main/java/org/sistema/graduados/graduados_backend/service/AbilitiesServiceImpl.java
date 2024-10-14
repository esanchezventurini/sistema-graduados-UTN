package org.sistema.graduados.graduados_backend.service;

import jakarta.annotation.PostConstruct;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class AbilitiesServiceImpl implements AbilitiesService {
    String ABILITIES_SET_NAME = System.getenv("ABILITIES_REDIS_SET_NAME");
    int limit;

    @Value("${environment}")
    private String activeProfile;

    private final RedisTemplate<String, String> redisTemplate;
    private final Logger logger;

    public AbilitiesServiceImpl(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.logger = Logger.getLogger(AbilitiesServiceImpl.class.getName());
        if (System.getenv("ABILITIES_LIMIT") == null) {
            this.limit = 10;
        } else {
            this.limit = Integer.parseInt(System.getenv("ABILITIES_LIMIT"));
        }
    }

    @PostConstruct
    public void uploadRedisAbilities() {
        String filePath = System.getenv("ABILITIES_FILE_PATH");
        if (filePath == null){
            filePath= "";
        }
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                redisTemplate.opsForZSet().add(ABILITIES_SET_NAME, line, 0);
            }
        } catch (IOException e) {
            logger.log(java.util.logging.Level.SEVERE, "Error reading abilities file.");
            if (!isTestEnvironment()) {
                throw new RuntimeException("Error reading abilities file.");
            }
        }
    }

    public List<String> search(String prefix) {
        Set<String> abilities = redisTemplate.opsForZSet().range(ABILITIES_SET_NAME, 0, -1);

        assert abilities != null;

        return abilities.stream()
                .filter(ability -> ability.toLowerCase().startsWith(prefix.toLowerCase()))
                .limit(limit)
                .collect(Collectors.toList());
    }

    private boolean isTestEnvironment() {
        return "test".equalsIgnoreCase(activeProfile);
    }
}
