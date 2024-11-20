package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UsersWithoutWorkResponseDTO {
    private Integer usersWithoutWork;
    private Double percentage;
    private Integer averageDaysUnemployed;
    private List<UnemployedUser> usersWithoutWorkList;
}
