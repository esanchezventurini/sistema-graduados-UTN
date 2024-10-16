package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.Abilities.Ability;

import java.util.List;

public interface AbilitiesMapper {
    List<Ability> getAbilities(List<String> ability);
}
