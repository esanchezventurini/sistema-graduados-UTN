package org.sistema.graduados.graduados_backend.Service;

import org.sistema.graduados.graduados_backend.model.Companies.Companies;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.sistema.graduados.graduados_backend.service.interfaces.CompaniesService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
@Profile("test")
public class AbilitiesServiceTestImpl implements AbilitiesService {
    @Override
    public void readAndSaveAbilitiesFromExcel() throws IOException {

    }

    @Override
    public void deleteAllAbilities() {

    }

    @Override
    public Boolean abilityExist(String companyName) {
        return true;
    }

    @Override
    public void addAbility(String companyName) {

    }
}
