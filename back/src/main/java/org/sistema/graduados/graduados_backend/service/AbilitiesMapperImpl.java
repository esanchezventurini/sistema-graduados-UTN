package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.user.WorkHistoryDTO;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;
import org.sistema.graduados.graduados_backend.repository.interfaces.AbilityRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobTitleRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AbilitiesMapperImpl implements AbilitiesMapper {
    private final ModelMapper mapper;
    private final AbilityRepository abilityRepository;
    private final JobTitleRepository jobTitleRepository;

    public AbilitiesMapperImpl(AbilityRepository abilityRepository,
                               JobTitleRepository jobTitleRepository) {
        this.abilityRepository = abilityRepository;
        this.jobTitleRepository = jobTitleRepository;
        this.mapper = new ModelMapper();
    }

    @Override
    public List<WorkHistory> mapToWorkHistoryList(List<WorkHistoryDTO> workHistoryDTO) {
        return workHistoryDTO.stream().map(this::mapToWorkHistory).collect(Collectors.toList());
    }

    @Override
    public List<EducationalHistory> mapToEducationalHistoryList(List<EducationalHistoryDTO> educationalHistoryDTO) {
        return educationalHistoryDTO.stream().map(this::mapToEducationalHistory).collect(Collectors.toList());
    }

    @Override
    public List<WorkHistoryDTO> mapToWorkHistoryDTOList(List<WorkHistory> workHistory) {
        return workHistory.stream().map(this::mapToWorkHistoryDTO).collect(Collectors.toList());
    }

    @Override
    public List<EducationalHistoryDTO> mapToEducationalHistoryDTOList(List<EducationalHistory> educationalHistory) {
        return educationalHistory.stream().map(this::mapToEducationalHistoryDTO).collect(Collectors.toList());
    }

    @Override
    public JobTitle mapJobTitle(String position) {
        return jobTitleRepository.findFirstByPosition(position);
    }

    private WorkHistory mapToWorkHistory(WorkHistoryDTO workHistoryDTO) {
        var workHistory = mapper.map(workHistoryDTO, WorkHistory.class);
        var abilities = mapAbilities(workHistoryDTO.getAbilities());
        workHistory.setAbilities(abilities);
        workHistory.setJobTitle(mapJobTitle(workHistoryDTO.getJobTitle()));
        return workHistory;
    }

    private EducationalHistory mapToEducationalHistory(EducationalHistoryDTO educationalHistoryDTO) {
        var educationalHistory = mapper.map(educationalHistoryDTO, EducationalHistory.class);
        var abilities = mapAbilities(educationalHistoryDTO.getAbilities());
        educationalHistory.setAbilities(abilities);
        return educationalHistory;
    }

    private WorkHistoryDTO mapToWorkHistoryDTO(WorkHistory workHistory) {
        var workHistoryDTO = mapper.map(workHistory, WorkHistoryDTO.class);
        workHistoryDTO.setAbilities(workHistory.getAbilitiesNames());
        workHistoryDTO.setJobTitle(workHistory.getJobTitle().getPosition());
        return workHistoryDTO;
    }

    private EducationalHistoryDTO mapToEducationalHistoryDTO(EducationalHistory educationalHistory) {
        var educationalHistoryDTO = mapper.map(educationalHistory, EducationalHistoryDTO.class);
        educationalHistoryDTO.setAbilities(educationalHistory.getAbilitiesNames());
        return educationalHistoryDTO;
    }

    @Override
    public Set<Ability> mapAbilities(Set<String> abilities) {
        return abilities.stream().map(abilityRepository::findFirstByAbility).collect(Collectors.toSet());
    }
}
