package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;

import java.io.IOException;
import java.util.List;

public interface AbilitiesService {
    void readAndSaveAbilitiesFromExcel() throws IOException;
    void deleteAllAbilities();
    List<Ability> findAbilitiesByResponsibilityLevel(Responsibility responsibility);
}
