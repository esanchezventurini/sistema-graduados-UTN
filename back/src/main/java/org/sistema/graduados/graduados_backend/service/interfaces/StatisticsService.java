package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface StatisticsService {
    List<HierarchicalPositionsResponseDto> getHierarchicalPositions(LocalDate startDate, LocalDate endDate);
}
