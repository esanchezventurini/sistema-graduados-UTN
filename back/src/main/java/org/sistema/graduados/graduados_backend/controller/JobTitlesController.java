package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.service.interfaces.RedisSearcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/jobTitles"
)
public class JobTitlesController {
    private final RedisSearcher abilitiesService;

    public JobTitlesController(RedisSearcher abilitiesService) {
        this.abilitiesService = abilitiesService;
    }

    @GetMapping()
    ResponseEntity<List<String>> getAbilities(@RequestParam String text, @RequestParam Boolean startsWith) {
        return ResponseEntity.ok(abilitiesService.searchJobTitles(text, startsWith));
    }
}
