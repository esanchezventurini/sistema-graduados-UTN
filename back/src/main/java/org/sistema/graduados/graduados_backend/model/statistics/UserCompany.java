package org.sistema.graduados.graduados_backend.model.statistics;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UserCompany {
    private String companyName;
    private Integer timeInCompany;
    private LocalDate startDate;
    private LocalDate endDate;

    public UserCompany(String companyName, Integer timeInCompany, LocalDate startDate, LocalDate endDate) {
        this.companyName = companyName;
        this.timeInCompany = timeInCompany;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
