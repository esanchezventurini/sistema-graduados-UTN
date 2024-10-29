package org.sistema.graduados.graduados_backend.dto.statistics;

import lombok.Getter;

import java.util.List;

@Getter
public class WorkPlaceResponseDto {
    private final List<WorkPlaceCount> workPlaceCount;
    private final List<WorkingAbroadUser> workingAbroadUsers;

    public WorkPlaceResponseDto(List<WorkPlaceCount> workPlaceCount, List<WorkingAbroadUser> workingAbroadUsers) {
        this.workPlaceCount = workPlaceCount;
        this.workingAbroadUsers = workingAbroadUsers;
    }
}
