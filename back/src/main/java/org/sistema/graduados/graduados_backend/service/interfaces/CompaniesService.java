package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.Companies.Companies;

import java.io.IOException;
import java.util.List;

public interface CompaniesService {
    void readAndSaveCompaniesFromExcel() throws IOException;
    void deleteAllCompanies();
    Boolean companyExist(String companyName);
    void addCompany(String companyName) throws IOException;
    public List<Companies> getAllCompanies();
}
