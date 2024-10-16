package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobTitleRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.springframework.stereotype.Service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class AbilitiesServiceImpl implements AbilitiesService {

    @Autowired
    private JobTitleRepository jobTitleRepository;

    @Override
    public void readAndSaveAbilitiesFromExcel() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(1); // Read the second sheet

        List<JobTitle> abilities = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(0)==null || row.getCell(0).getStringCellValue().isEmpty()){
                break;
            }

            JobTitle jobTitle = new JobTitle();
            jobTitle.setSector(row.getCell(0).getStringCellValue());
            jobTitle.setPosition(row.getCell(1).getStringCellValue());
            jobTitle.setResponsibilityLevel(Responsibility.valueOf(getCellValue(row.getCell(2))));

            abilities.add(jobTitle);
        }

        workbook.close();
        jobTitleRepository.saveAll(abilities);
    }

    private String getCellValue(Cell cell) {
        return cell == null ? "" : cell.getStringCellValue();
    }

    @Override
    public void deleteAllAbilities() {
        jobTitleRepository.deleteAll();
    }

    @Override
    public List<JobTitle> findAbilitiesByResponsibilityLevel(Responsibility responsibility) {
        return jobTitleRepository.findAllByResponsibilityLevel(responsibility);
    }
}