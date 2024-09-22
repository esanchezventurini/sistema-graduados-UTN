package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/api/appConfig"
)
@CrossOrigin(origins = "http://localhost:3000")
public class AppConfigController {
    private final AppConfigService appConfigService;
    private final UserService userService;

    @Autowired
    public AppConfigController(AppConfigService appConfigService, UserService userService) {
        this.appConfigService = appConfigService;
        this.userService = userService;
    }

    @GetMapping()
    ResponseEntity<AppConfig> getCurrentConfig() {
        return ResponseEntity.ok(appConfigService.getCurrentConfig());
    }

    @PostMapping()
    ResponseEntity<AppConfig> createNewConfig(@RequestBody NewConfigDTO newConfigDTO) {
        var isAdmin = userService.currentUserIsAdmin();
        if (!isAdmin) throw new AccessDeniedException("Only admins can create a new config");

        var newConfig = appConfigService.createNewConfig(newConfigDTO);
        return ResponseEntity.ok(newConfig);
    }
}


