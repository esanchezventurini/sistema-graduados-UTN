package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class AverageToGetFirstJobResponseDTO {
    private Integer totalAverage;
    private List<AverageToGetFirstJobPerYearDTO> averageToGetFirstJobPerYears;
}
