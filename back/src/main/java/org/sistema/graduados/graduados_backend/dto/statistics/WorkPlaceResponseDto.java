package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class WorkPlaceResponseDto {
    private String employerCountry;
    private Integer amount;
}
