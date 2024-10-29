package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DaysToGraduatePerYearDTO {
    private Integer year;
    private Integer averageDays;
}
