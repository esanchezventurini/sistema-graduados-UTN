package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.service.interfaces.ValidateCredentialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/validators/graduate"
)
@CrossOrigin(origins = "http://localhost:3000")

public class ValidateGraduateController {
    private final ValidateCredentialService validateCredentialService;

    @Autowired
    public ValidateGraduateController(ValidateCredentialService validateCredentialService) {
        this.validateCredentialService = validateCredentialService;
    }


    @GetMapping("/validateCredential/{token}")
    ResponseEntity<Boolean> getCredential(@PathVariable String token) {
        return ResponseEntity.ok(validateCredentialService.validateToken(token));
    }

}
