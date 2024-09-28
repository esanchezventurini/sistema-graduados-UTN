package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(
        path = "/api/appConfig"
)
public class AppConfigController {
    private final AppConfigService appConfigService;

    @Autowired
    public AppConfigController(AppConfigService appConfigService) {
        this.appConfigService = appConfigService;
    }

    @GetMapping()
    ResponseEntity<AppConfig> getCurrentConfig() {
        log.info("Request to get current app config");
        AppConfig appConfig = appConfigService.getCurrentConfig();
        log.info("Current app config obtained successfully");
        return ResponseEntity.ok(appConfig);
    }

    @PostMapping()
    ResponseEntity<AppConfig> createNewConfig(@RequestBody NewConfigDTO newConfigDTO) {
        log.info("Request to create a new app config");
        var newConfig = appConfigService.createNewConfig(newConfigDTO);
        log.info("New app config created successfully");
        return ResponseEntity.ok(newConfig);
    }
}


