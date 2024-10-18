package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.user.WorkHistoryDTO;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;

import java.util.List;
import java.util.Set;

public interface AbilitiesMapper {
    List<WorkHistory> mapToWorkHistoryList(List<WorkHistoryDTO> workHistoryDTO);
    List<EducationalHistory> mapToEducationalHistoryList(List<EducationalHistoryDTO> educationalHistoryDTO);
    List<WorkHistoryDTO> mapToWorkHistoryDTOList(List<WorkHistory> workHistory);
    List<EducationalHistoryDTO> mapToEducationalHistoryDTOList(List<EducationalHistory> educationalHistory);
    Set<Ability> mapAbilities(Set<String> abilities);
    JobTitle mapJobTitle(String position);
}
