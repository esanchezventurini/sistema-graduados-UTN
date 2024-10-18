package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.sistema.graduados.graduados_backend.model.Companies.Companies;
import org.sistema.graduados.graduados_backend.repository.interfaces.CompaniesRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.CompaniesService;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CompaniesServiceImpl implements CompaniesService {

    private CompaniesRepository companiesRepository;

    @Override
    public void readAndSaveCompaniesFromExcel() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(3); // Read the Fourth sheet

        List<Companies> companies = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(0)==null || row.getCell(0).getStringCellValue().isEmpty()){
                break;
            }
            companies.add(new Companies(row.getCell(0).getStringCellValue()));
        }

        workbook.close();
        companiesRepository.saveAll(companies);
    }

    @Override
    public void deleteAllCompanies() {
        companiesRepository.deleteAll();
    }

    @Override
    public List<Companies> getAllCompanies() {
        return companiesRepository.findAll();
    }
    @Override
    public Boolean companyExist(String companyName){
        return companiesRepository.findByName(companyName);
    }

    @Override
    public void addCompany(String companyName) throws IOException {
        if (!this.companyExist(companyName)) {
            // Add company to repository
            companiesRepository.save(new Companies(companyName));

            // Add company to Excel file
            InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
            assert excelFile != null;
            Workbook workbook = new XSSFWorkbook(excelFile);
            Sheet sheet = workbook.getSheetAt(3); // Read the Fourth sheet

            int lastRowNum = sheet.getLastRowNum();
            Row newRow = sheet.createRow(lastRowNum + 1);
            Cell newCell = newRow.createCell(0);
            newCell.setCellValue(companyName);

            try (FileOutputStream outputStream = new FileOutputStream("src/main/resources/aptitudes.xlsx")) {
                workbook.write(outputStream);
            }

            workbook.close();
        }
    }
}
