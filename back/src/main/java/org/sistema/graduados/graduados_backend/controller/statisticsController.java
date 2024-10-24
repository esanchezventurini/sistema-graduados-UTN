package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.statistics.CommonsAbilitiesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.CommonsRolesResponseDto;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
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
public class statisticsController {

    StatisticsService statisticsService;

    @Autowired
    public statisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/hierarchicalPositions")
    ResponseEntity<List<HierarchicalPositionsResponseDto>> getHierarchicalPositions(@RequestParam(required = false) String startYear,
                                                                                    @RequestParam(required = false) String endYear,
                                                                                    @RequestParam(required = false) String career) {
        return ResponseEntity.ok(statisticsService.getHierarchicalPositions(startYear, endYear,career));
    }

    @GetMapping("/commonsRoles")
    ResponseEntity<List<CommonsRolesResponseDto>> getTheMostCommonsRoles(@RequestParam(required = false) String startYear,
                                                                         @RequestParam(required = false) String endYear,
                                                                         @RequestParam(required = false) String career,
                                                                         @RequestParam(required = false) Integer amount) {
        return ResponseEntity.ok(statisticsService.getTheMostCommonsRoles(startYear, endYear,career,amount));
    }

    @GetMapping("/daysToReachHierarchicalPosition")
    ResponseEntity<Integer> daysToReachHierarchicalPosition(@RequestParam(required = false) String career,
                                                            @RequestParam String hierarchicalPosition) {
        return ResponseEntity.ok(statisticsService.daysToReachHierarchicalPosition(career, hierarchicalPosition));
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
}
