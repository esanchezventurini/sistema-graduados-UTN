package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.statistics.*;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/statistics"
)
public class StatisticsController {

    StatisticsService statisticsService;

    @Autowired
    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/hierarchicalPositions")
    ResponseEntity<List<HierarchicalPositionsResponseDto>> getHierarchicalPositions(@RequestParam(required = false) String startYear,
                                                                                    @RequestParam(required = false) String endYear,
                                                                                    @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getHierarchicalPositions(startYear, endYear,career));
    }

    @GetMapping("/commonAreas")
    ResponseEntity<List<CommonAreasResponseDto>> getTheMostCommonsAreas(@RequestParam(required = false) String startYear,
                                                                        @RequestParam(required = false) String endYear,
                                                                        @RequestParam(required = false) String career,
                                                                        @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getTheMostCommonAreas(startYear, endYear,career,amount));
    }

    @GetMapping("/daysToReachHierarchicalPosition")
    ResponseEntity<Integer> daysToReachHierarchicalPosition(@RequestParam(required = false) String career,
                                                            @RequestParam String hierarchicalPosition) {
        return ResponseEntity.ok(statisticsService.daysToReachHierarchicalPosition(career, hierarchicalPosition));
    }

    @GetMapping("/averageTimeInCompany")
    ResponseEntity<Integer> averageTimeInCompany(@RequestParam(required = false) String startYear,
                                                @RequestParam(required = false) String endYear,
                                                @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.averageTimeInCompany(startYear, endYear, career));
    }

    @GetMapping("/workPlace")
    ResponseEntity<WorkPlaceResponseDto> getWorkPlace(@RequestParam(required = false) String startYear,
                                                      @RequestParam(required = false) String endYear,
                                                      @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getWorkPlace(startYear, endYear, career));
    }

    @GetMapping("/commonRoles")
    ResponseEntity<List<CommonRolesResponseDto>> getTheMostCommonRoles(@RequestParam(required = false) String startYear,
                                                                       @RequestParam(required = false) String endYear,
                                                                       @RequestParam(required = false) String career,
                                                                       @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getTheMostCommonRoles(startYear, endYear,career,amount));
    }

    @GetMapping("/commonAbilities")
    ResponseEntity<List<CommonsAbilitiesResponseDto>> getCommonAbilities(@RequestParam(required = false) String career,
                                                                         @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getCommonAbilities(career, amount));
    }

    @GetMapping("/commonWorkAbilities")
    ResponseEntity<List<CommonsAbilitiesResponseDto>> getCommonWorkAbilities(@RequestParam(required = false) String career,
                                                                             @RequestParam(required = false) Integer amount,
                                                                             @RequestParam(required = false) String startYear,
                                                                             @RequestParam(required = false) String endYear) {
        return ResponseEntity.ok(statisticsService.getCommonWorkAbilities(career, amount, startYear, endYear));
    }

    @GetMapping("/commonAbilitiesUnemployedGraduates")
    ResponseEntity<List<CommonsAbilitiesResponseDto>> getCommonAbilitiesUnemployedGraaduates(@RequestParam(required = false) String career,
                                                                         @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getCommonAbilitiesUnemployedGraduates(career, amount));
    }

    @GetMapping("/commonCompanies")
    ResponseEntity<List<CommonCompaniesResponseDto>> getCommonCompanies(@RequestParam(required = false) String career,
                                                                        @RequestParam(required = false) Integer amount,
                                                                        @RequestParam(required = false) String startYear,
                                                                        @RequestParam(required = false) String endYear) {
        return ResponseEntity.ok(statisticsService.getCommonCompanies(startYear, endYear, career, amount));
    }

    @GetMapping("/mostCommonSectorsHierarchicalPosition")
    ResponseEntity<List<CommonSectorsPerResponsabilityLevelDto>> getMostCommonSectorHierarchicalPosition(@RequestParam(required = false) String career,
                                                                                                         @RequestParam(required = false) Integer amount,
                                                                                                         @RequestParam(required = false) String startYear,
                                                                                                         @RequestParam(required = false) String endYear) {
        return ResponseEntity.ok(statisticsService.getMostCommonSectorHierarchicalPosition(career, amount, startYear, endYear));
    }

    @GetMapping("/usersWithoutWork")
    ResponseEntity<UsersWithoutWorkResponseDTO> getUsersWithoutWork(@RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getUsersWithoutWork(career));
    }

    @GetMapping("/daysToGraduate")
    ResponseEntity<DaysToGraduateDTO> getDaysToGraduate(@RequestParam(required = false) String career,
                                                        @RequestParam(required = false) String startYear,
                                                        @RequestParam(required = false) String endYear,
                                                        @RequestParam Integer years) {
        return ResponseEntity.ok(statisticsService.getDaysToGraduate(career, startYear, endYear, years));
    }

    @GetMapping("/graduatesWithPostGraduateDegrees")
    ResponseEntity<List<GraduatesWithPostGraduateDegreesResponseDTO>> getGraduatesWithPostGraduateDegrees(
            @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getGraduatesWithPostGraduateDegrees(career));
    }

    @GetMapping("/averageToGetFirstJob")
    ResponseEntity<AverageToGetFirstJobResponseDTO> getAverageToGetFirstJob(@RequestParam(required = false) String career,
                                                                            @RequestParam(required = false) String startYear,
                                                                            @RequestParam(required = false) String endYear,
                                                                            @RequestParam Integer years) {
        return ResponseEntity.ok(statisticsService.getAverageToGetFirstJob(career, startYear, endYear, years));
    }

    @GetMapping("/topFirstJobCommonCompanies")
    ResponseEntity<List<FirstJobCommonCompaniesResponseDTO>> getTopFirstJobCommonCompanies(@RequestParam(required = false) String career,
                                                                                           @RequestParam(required = false) String startYear,
                                                                                           @RequestParam(required = false) String endYear,
                                                                                           @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getTopFirstJobCommonCompanies(career, startYear, endYear, amount));
    }

    @GetMapping("/topFirstJobCommonJobTitles")
    ResponseEntity<List<FirstJobCommonJobTitleResponseDTO>> getTopFirstJobCommonJobTitles(@RequestParam(required = false) String career,
                                                                                           @RequestParam(required = false) String startYear,
                                                                                           @RequestParam(required = false) String endYear,
                                                                                           @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getTopFirstJobCommonJobTitles(career, startYear, endYear, amount));
    }

    @GetMapping("/graduatesWithAptitudes")
    ResponseEntity<List<GraduateWithAptitudeResponseDTO>> getGraduatesWithAptitudes(@RequestParam List<String> aptitudes,
                                                                                   @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getGraduatesWithAptitudes(aptitudes, career));
    }

    @GetMapping("/graduatesInCompanies")
    ResponseEntity<List<GraduateInCompanyResponseDTO>> getGraduatesInCompanies(@RequestParam List<String> companies,
                                                                              @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getGraduatesInCompanies(companies, career));
    }

    @GetMapping("/graduatesInJobTitles")
    ResponseEntity<List<GraduateInJobTitleResponseDTO>> getGraduatesInJobTitles(@RequestParam List<String> jobTitles,
                                                                              @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getGraduatesInJobTitles(jobTitles, career));
    }

    @GetMapping("/freelancerOrEntrepreneurGraduates")
    ResponseEntity<FreelancerOrEntrepreneurGraduatesDTO> getFreelancerOrEntrepreneurGraduates(@RequestParam(required = false) String career,
    @RequestParam(required = false) String startYear,
    @RequestParam(required = false) String endYear) {
        return ResponseEntity.ok(statisticsService.getFreelancerOrEntrepreneurGraduates(career, startYear, endYear));
    }
}
