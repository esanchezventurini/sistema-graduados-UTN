package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.statistics.CommonsRolesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.WorkPlaceResponseDto;

import java.util.List;

public interface StatisticsService {
    List<HierarchicalPositionsResponseDto> getHierarchicalPositions(String startYear, String endYear, String career);
    List<CommonsRolesResponseDto> getTheMostCommonsRoles(String startYear, String endYear, String career, Integer amount);
    Integer daysToReachHierarchicalPosition(String career, String hierarchicalPosition);
    Integer averageTimeInCompany(String startYear,String endYear,String career);
    List<WorkPlaceResponseDto> getWorkPlace(String startYear, String endYear, String career);
}
