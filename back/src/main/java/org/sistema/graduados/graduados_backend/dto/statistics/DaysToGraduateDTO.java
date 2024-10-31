package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DaysToGraduateDTO {
    private Integer totalAverage;
    private List<DaysToGraduatePerYearDTO> daysToGraduatePerYears;
}
