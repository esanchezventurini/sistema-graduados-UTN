package org.sistema.graduados.graduados_backend.service.interfaces;

import java.io.IOException;

public interface AbilitiesService {
    void readAndSaveAbilitiesFromExcel() throws IOException;
    void deleteAllAbilities();
    Boolean abilityExist(String abilityName);
    void addAbility(String ability);
}
