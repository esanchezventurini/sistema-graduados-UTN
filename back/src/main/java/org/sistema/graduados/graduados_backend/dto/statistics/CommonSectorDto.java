package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonSectorDto {
    private String sector;
    private Integer count;

    public CommonSectorDto(String sector, Integer count) {
        this.sector = sector;
        this.count = count;
    }
}
