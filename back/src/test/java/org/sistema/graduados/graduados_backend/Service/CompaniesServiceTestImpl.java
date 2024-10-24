package org.sistema.graduados.graduados_backend.Service;

import org.sistema.graduados.graduados_backend.model.Companies.Companies;
import org.sistema.graduados.graduados_backend.service.interfaces.CompaniesService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@Profile("test")
public class CompaniesServiceTestImpl implements CompaniesService {
    @Override
    public void readAndSaveCompaniesFromExcel() throws IOException {

    }

    @Override
    public void deleteAllCompanies() {

    }

    @Override
    public Boolean companyExist(String companyName) {
        return null;
    }

    @Override
    public void addCompany(String companyName) throws IOException {

    }

    @Override
    public List<Companies> getAllCompanies() {
        return List.of();
    }
}
