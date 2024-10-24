package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.service.interfaces.RedisSearcher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/abilities"
)
public class AbilitiesController {
    private final RedisSearcher abilitiesService;

    public AbilitiesController(RedisSearcher abilitiesService) {
        this.abilitiesService = abilitiesService;
    }

    @GetMapping()
    ResponseEntity<List<String>> getAbilities(@RequestParam String text, @RequestParam Boolean startsWith) {
        return ResponseEntity.ok(abilitiesService.searchAbilities(text, startsWith));
    }
    @GetMapping("/companies")
    ResponseEntity<List<String>> getCompanies(@RequestParam String text, @RequestParam Boolean startsWith) {
        return ResponseEntity.ok(abilitiesService.searchCompanies(text, startsWith));
    }
}
