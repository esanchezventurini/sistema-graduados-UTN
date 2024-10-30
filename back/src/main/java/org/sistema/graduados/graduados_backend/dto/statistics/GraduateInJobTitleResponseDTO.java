package org.sistema.graduados.graduados_backend.dto.statistics;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GraduateInJobTitleResponseDTO {
    private String jobTitle;
    private Integer amount;
    private Double percentage;
}
