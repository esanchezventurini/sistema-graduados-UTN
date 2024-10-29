package org.sistema.graduados.graduados_backend.dto.statistics;


import java.util.List;

public record WorkPlaceResponseDto(List<WorkPlaceCount> workPlaceCount, List<WorkingAbroadUser> workingAbroadUsers) {
}
