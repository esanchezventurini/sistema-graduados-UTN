package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.statistics.*;

import java.util.List;

public interface StatisticsService {
    List<HierarchicalPositionsResponseDto> getHierarchicalPositions(String startYear, String endYear, String career);

    List<CommonAreasResponseDto> getTheMostCommonAreas(String startYear, String endYear, String career, Integer amount);

    Integer daysToReachHierarchicalPosition(String career, String hierarchicalPosition);

    List<CommonsAbilitiesResponseDto> getCommonAbilities(String career, Integer amount);

    List<CommonsAbilitiesResponseDto> getCommonWorkAbilities(String career, Integer amount, String startYear, String endYear);

    List<CommonsAbilitiesResponseDto> getCommonAbilitiesUnemployedGraduates(String career, Integer amount);

    Integer averageTimeInCompany(String startYear, String endYear, String career);

    WorkPlaceResponseDto getWorkPlace(String startYear, String endYear, String career);

    List<CommonRolesResponseDto> getTheMostCommonRoles(String startYear, String endYear, String career, Integer amount);

    List<CommonCompaniesResponseDto> getCommonCompanies(String startYear, String endYear, String career, Integer amount);

    List<CommonSectorsPerResponsabilityLevelDto> getMostCommonSectorHierarchicalPosition(String career, Integer amount, String startYear, String endYear);

    UsersWithoutWorkResponseDTO getUsersWithoutWork(String career);

    DaysToGraduateDTO getDaysToGraduate(String career, String startYear, String endYear, Integer years);

    List<GraduatesWithPostGraduateDegreesResponseDTO> getGraduatesWithPostGraduateDegrees(String career);

    AverageToGetFirstJobResponseDTO getAverageToGetFirstJob(String career, String startYear, String endYear, Integer years);

    List<FirstJobCommonCompaniesResponseDTO> getTopFirstJobCommonCompanies(String career,String startYear, String endYear, Integer amount);

    List<FirstJobCommonJobTitleResponseDTO> getTopFirstJobCommonJobTitles(String career,String startYear, String endYear, Integer amount);

    List<GraduateWithAptitudeResponseDTO> getGraduatesWithAptitudes(List<String> aptitudes,String career);

    List<GraduateInCompanyResponseDTO> getGraduatesInCompanies(List<String> companies,String career);

    List<GraduateInJobTitleResponseDTO> getGraduatesInJobTitles(List<String> jobTitles,String career);

    FreelancerOrEntrepreneurGraduatesDTO getFreelancerOrEntrepreneurGraduates(String career, String startYear, String endYear);
}

