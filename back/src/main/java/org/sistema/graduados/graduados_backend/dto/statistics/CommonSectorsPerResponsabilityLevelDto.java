package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class CommonSectorsPerResponsabilityLevelDto {
    private String responsibilityLevel;
    List<CommonSectorDto> mostCommonSector = new ArrayList<>();

    public CommonSectorsPerResponsabilityLevelDto(String responsibilityLevel) {
        this.responsibilityLevel = responsibilityLevel;
    }

    public void addCommonSector(String sector, Integer count) {
        mostCommonSector.add(new CommonSectorDto(sector, count));
    }
}
