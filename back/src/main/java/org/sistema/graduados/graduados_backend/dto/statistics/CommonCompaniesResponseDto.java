package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CommonCompaniesResponseDto {
    private String companyName;
    private Integer count;
    private Integer averageTimeInCompany;

    public CommonCompaniesResponseDto(String companyName, Integer count, Integer averageTimeInCompany) {
        this.companyName = companyName;
        this.count = count;
        this.averageTimeInCompany = averageTimeInCompany;
    }
}
