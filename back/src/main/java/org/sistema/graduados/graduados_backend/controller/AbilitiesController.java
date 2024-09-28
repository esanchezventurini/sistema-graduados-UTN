package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/abilities"
)
//TODO: sacar hardcodeado de la URL
@CrossOrigin(origins = "http://localhost:3000")
public class AbilitiesController {
    private final AbilitiesService abilitiesService;

    public AbilitiesController(AbilitiesService abilitiesService) {
        this.abilitiesService = abilitiesService;
    }

    @GetMapping()
    ResponseEntity<List<String>> getJobPosts(@RequestParam String prefix) {
        return ResponseEntity.ok(abilitiesService.search(prefix));
    }
}
