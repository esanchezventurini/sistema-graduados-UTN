package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.repository.interfaces.AbilityRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.springframework.stereotype.Service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class AbilitiesServiceImpl implements AbilitiesService {

    @Autowired
    private AbilityRepository abilityRepository;

    @Override
    public void readAndSaveAbilitiesFromExcel() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(1); // Read the second sheet

        List<Ability> abilities = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(0)==null || row.getCell(0).getStringCellValue().isEmpty()){
                break;
            }

            Ability ability = new Ability();
            ability.setSector(row.getCell(0).getStringCellValue());
            ability.setPosition(row.getCell(1).getStringCellValue());
            ability.setResponsibilityLevel(Responsibility.valueOf(getCellValue(row.getCell(2))));

            abilities.add(ability);
        }

        workbook.close();
        abilityRepository.saveAll(abilities);
    }

    private String getCellValue(Cell cell) {
        return cell == null ? "" : cell.getStringCellValue();
    }

    @Override
    public void deleteAllAbilities() {
        abilityRepository.deleteAll();
    }

    @Override
    public List<Ability> findAbilitiesByResponsibilityLevel(Responsibility responsibility) {
        return abilityRepository.findAllByResponsibilityLevel(responsibility);
    }
}