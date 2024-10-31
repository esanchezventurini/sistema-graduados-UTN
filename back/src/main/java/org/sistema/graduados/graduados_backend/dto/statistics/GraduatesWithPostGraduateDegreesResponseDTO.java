package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;

@Getter
@Setter
public class GraduatesWithPostGraduateDegreesResponseDTO {
    private  WorkingAbroadUser workingAbroadUser;
    private EducationalHistoryDTO educationalHistory;
}
