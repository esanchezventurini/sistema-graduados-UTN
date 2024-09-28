package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateCredentialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(
        path = "/validators/graduate"
)
public class ValidateGraduateController {
    private final ValidateCredentialService validateCredentialService;

    @Autowired
    public ValidateGraduateController(ValidateCredentialService validateCredentialService) {
        this.validateCredentialService = validateCredentialService;
    }


    @GetMapping("/validateCredential/{token}")
    ResponseEntity<Boolean> getCredential(@PathVariable String token) {
        log.info("Request to validate credential");
        Boolean isValid = validateCredentialService.validateToken(token);
        log.info("Credential validated successfully");
        return ResponseEntity.ok(isValid);
    }

}
