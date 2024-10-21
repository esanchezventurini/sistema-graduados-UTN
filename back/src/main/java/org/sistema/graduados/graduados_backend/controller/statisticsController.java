package org.sistema.graduados.graduados_backend.controller;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.statistics.HierarchicalPositionsResponseDto;
import org.sistema.graduados.graduados_backend.service.interfaces.StatisticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(
        path = "/api/statistics"
)
@AllArgsConstructor
public class statisticsController {

    StatisticsService statisticsService;

    @GetMapping("/hierarchicalPositions")
    ResponseEntity<List<HierarchicalPositionsResponseDto>> getHierarchicalPositions(@RequestParam String startYear,
                                                                                    @RequestParam String endYear) {
        LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
        LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
        return ResponseEntity.ok(statisticsService.getHierarchicalPositions(startDate, endDate));
    }
}
