package org.sistema.graduados.graduados_backend.service;

import jakarta.annotation.PostConstruct;
import org.sistema.graduados.graduados_backend.service.interfaces.RedisSearcher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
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
@Profile("!test")
public class RedisSearcherImpl implements RedisSearcher {
    String ABILITIES_SET_NAME;
    String JOB_TITLES_SET_NAME;
    int limit;

    @Value("${environment}")
    private String activeProfile;

    private final RedisTemplate<String, String> redisTemplate;
    private final Logger logger;

    public RedisSearcherImpl(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.logger = Logger.getLogger(RedisSearcherImpl.class.getName());
        if (System.getenv("ABILITIES_LIMIT") == null) {
            this.limit = 10;
        } else {
            this.limit = Integer.parseInt(System.getenv("ABILITIES_LIMIT"));
        }
        if (System.getenv("ABILITIES_REDIS_SET_NAME")!= null){
            this.ABILITIES_SET_NAME = System.getenv("ABILITIES_REDIS_SET_NAME");
        }
        else {
            this.ABILITIES_SET_NAME = "abilities";
        }
        if(System.getenv("JOB_TITLES_REDIS_SET_NAME")!=null){
            this.JOB_TITLES_SET_NAME = System.getenv("JOB_TITLES_REDIS_SET_NAME");
        }
        else {
            this.JOB_TITLES_SET_NAME = "job_titles";
        }
    }

    @PostConstruct
    public void uploadRedisAbilities() {
        uploadSetToRedis("ABILITIES_FILE_PATH", ABILITIES_SET_NAME);
        uploadSetToRedis("JOB_TITLE_FILE_PATH", JOB_TITLES_SET_NAME);
    }

    private void uploadSetToRedis(String filePathEnvironmentVariable, String setName) {
        String filePath = System.getenv(filePathEnvironmentVariable);
        if (filePath == null){
            filePath = "src/main/resources/" + setName + ".txt";
        }

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            if (Boolean.TRUE.equals(redisTemplate.hasKey(setName))) {
                redisTemplate.delete(setName);
            }

            while ((line = br.readLine()) != null) {
                redisTemplate.opsForZSet().add(setName, line, 0);
            }
        } catch (IOException e) {
            logger.log(java.util.logging.Level.SEVERE, "Error reading file with path: " + filePath);
            if (!isTestEnvironment()) {
                throw new RuntimeException("Error reading " + setName + " file.");
            }
        }
    }

    public List<String> searchAbilities(String prefix, Boolean startsWith) {
        return search(prefix, ABILITIES_SET_NAME, startsWith);
    }

    public List<String> searchJobTitles(String prefix, Boolean startsWith) {
        return search(prefix, JOB_TITLES_SET_NAME, startsWith);
    }

    public List<String> search(String prefix, String setName, Boolean startsWith) {
        Set<String> abilities = redisTemplate.opsForZSet().range(setName, 0, -1);

        assert abilities != null;

        return abilities.stream()
                .filter(ability ->
                        (startsWith && ability.toLowerCase().startsWith(prefix.toLowerCase()) ||
                        (!startsWith && ability.toLowerCase().contains(prefix.toLowerCase()))))
                .limit(limit)
                .collect(Collectors.toList());
    }

    private boolean isTestEnvironment() {
        return "test".equalsIgnoreCase(activeProfile);
    }
}
