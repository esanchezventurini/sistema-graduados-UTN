package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.*;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceRequest;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.service.interfaces.PasswordResetTokenService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/api/auth"
)
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    @Autowired
    public AuthController(UserService userService,
                          JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @GetMapping()
    public ResponseEntity<VerifyAccountExistenceResponse> verifyExistence(VerifyAccountExistenceRequest request) {
        return ResponseEntity.ok(userService.verifyExistence(request.getEmail(), request.getDni()));
    }

    @PostMapping()
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid RegisterUserDTO user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        var authenticatedUser = userService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        var loginResponse = new LoginResponseDTO(jwtToken, jwtService.getExpirationTime(), authenticatedUser.getPicture(), authenticatedUser.getFullName());

        return ResponseEntity.ok(loginResponse);
    }
}
