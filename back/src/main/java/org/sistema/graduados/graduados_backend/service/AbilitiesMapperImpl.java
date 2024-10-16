package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.repository.interfaces.AbilityRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesMapper;

import java.util.List;

public class AbilitiesMapperImpl implements AbilitiesMapper {
    private final AbilityRepository abilityRepository;

    public AbilitiesMapperImpl(AbilityRepository abilityRepository) {
        this.abilityRepository = abilityRepository;
    }

    @Override
    public List<Ability> getAbilities(List<String> abilities) {
        return abilities.stream().map(abilityRepository::findFirstByAbility).toList();
    }
}
