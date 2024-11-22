package org.sistema.graduados.graduados_backend.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Companies.Companies;
import org.sistema.graduados.graduados_backend.repository.interfaces.AbilityRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.CompaniesRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.RedisSearcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Profile("!test")
@Slf4j
public class RedisSearcherImpl implements RedisSearcher {
    String ABILITIES_SET_NAME;
    String JOB_TITLES_SET_NAME;
    String COMPANIES_SET_NAME = "companies";
    int limit;

    @Value("${environment}")
    private String activeProfile;

    private final RedisTemplate<String, String> redisTemplate;

    private final CompaniesRepository companiesRepository;

    private final AbilityRepository abilityRepository;

    public RedisSearcherImpl(RedisTemplate<String, String> redisTemplate, CompaniesRepository companiesRepository, AbilityRepository abilityRepository) {
        this.redisTemplate = redisTemplate;
        this.companiesRepository = companiesRepository;
        this.abilityRepository = abilityRepository;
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
    public void uploadRedisAbilities() throws IOException {
       updateSetToRedisAbilities();
       updateSetToRedisJobTitle();
       updateSetToRedisCompanies();
    }

    private void updateSetToRedisJobTitle() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(1); // Read the second sheet

        updateSetToRedis(workbook, sheet, JOB_TITLES_SET_NAME);
    }


    private void updateSetToRedis(Workbook workbook, Sheet sheet, String setName) throws IOException {
        List<String> abilities = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(1)==null || row.getCell(1).getStringCellValue().isEmpty()){
                break;
            }
            abilities.add(row.getCell(1).getStringCellValue());
        }
        workbook.close();
        if (Boolean.TRUE.equals(redisTemplate.hasKey(setName))) {
            redisTemplate.delete(setName);
        }
        for (String ability : abilities) {
            redisTemplate.opsForZSet().add(setName, ability, 0);
        }
    }

    @Override
    public void updateSetToRedisAbilities() {
        List<Ability> abilities = abilityRepository.findAll();
        if (Boolean.TRUE.equals(redisTemplate.hasKey(ABILITIES_SET_NAME))) {
            redisTemplate.delete(ABILITIES_SET_NAME);
        }
        for (Ability ability : abilities) {
            redisTemplate.opsForZSet().add(ABILITIES_SET_NAME, ability.getAbility(), 0);
        }
    }

    @Override
    public void updateSetToRedisCompanies(){
        List<Companies> companies = companiesRepository.findAll();
        if (Boolean.TRUE.equals(redisTemplate.hasKey(COMPANIES_SET_NAME))) {
            redisTemplate.delete(COMPANIES_SET_NAME);
        }
        for (Companies company : companies) {
            redisTemplate.opsForZSet().add(COMPANIES_SET_NAME, company.getName(), 0);
        }

    }
    public List<String> searchAbilities(String prefix, Boolean startsWith) {
        updateSetToRedisAbilities();
        return search(prefix, ABILITIES_SET_NAME, startsWith);
    }

    public List<String> searchJobTitles(String prefix, Boolean startsWith) {
        return search(prefix, JOB_TITLES_SET_NAME, startsWith);
    }
    public List<String> searchCompanies(String prefix, Boolean startsWith) {
        updateSetToRedisCompanies();
        return search(prefix, COMPANIES_SET_NAME, startsWith);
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
