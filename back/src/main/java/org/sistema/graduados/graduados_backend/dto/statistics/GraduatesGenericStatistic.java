package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GraduatesGenericStatistic {
    private String type;
    private Integer amount;

    public GraduatesGenericStatistic(String type, Integer amount) {
        this.type = type;
        this.amount = amount;
    }
}
