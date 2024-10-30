package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GraduateWithAptitudeResponseDTO {
    private String aptitude;
    private Integer amount;
    private Double percentage;


}
