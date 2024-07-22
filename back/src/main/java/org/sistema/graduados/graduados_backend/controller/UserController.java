package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(
        path = "/api/users"
)
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService,
                          JwtService jwtService) {
        this.userService = userService;
    }

    @RequestMapping(
            method = RequestMethod.GET,
            produces = APPLICATION_JSON_VALUE
    )
    ResponseEntity<List<UserResponseDTO>> getUsers() {
        return ResponseEntity.ok(userService.getUsers());
    }

    @GetMapping("/me")
    ResponseEntity<UserResponseDTO> authenticatedUser() {
        var currentUser = userService.getCurrentUser();

        return ResponseEntity.ok(currentUser);
    }

    //Endpoint para probar el token CSRF
    @PostMapping("/prueba")
    ResponseEntity<String> prueba() {
        return ResponseEntity.ok("Funciona bien");
    }
}
