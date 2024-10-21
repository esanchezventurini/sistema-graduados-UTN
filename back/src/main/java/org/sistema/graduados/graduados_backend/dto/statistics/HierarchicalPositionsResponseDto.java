package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;

@Getter
@Setter
public class HierarchicalPositionsResponseDto {
    private Responsibility responsibility;
    private Integer count;
}
