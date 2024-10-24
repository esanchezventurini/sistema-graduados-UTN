package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.statistics.CommonsAbilitiesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.CommonsRolesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;

import java.util.List;

public interface StatisticsService {
    List<HierarchicalPositionsResponseDto> getHierarchicalPositions(String startYear, String endYear, String career);
    List<CommonsRolesResponseDto> getTheMostCommonsRoles(String startYear, String endYear, String career, Integer amount);
    Integer daysToReachHierarchicalPosition(String career, String hierarchicalPosition);
    List<CommonsAbilitiesResponseDto> getCommonAbilities(String career, Integer amount);
    List<CommonsAbilitiesResponseDto> getCommonWorkAbilities(String career, Integer amount, String startYear, String endYear);
}
