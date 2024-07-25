package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.LoginUserDTO;
import org.sistema.graduados.graduados_backend.dto.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.UserResponseDTO;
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
    private final PasswordResetTokenService tokenService;

    @Autowired
    public AuthController(UserService userService,
                          JwtService jwtService,
                          PasswordResetTokenService tokenService) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.tokenService = tokenService;
    }

    @PostMapping()
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid RegisterUserDTO user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        var authenticatedUser = userService.authenticate(loginUserDto);

        String jwtToken = jwtService.generateToken(authenticatedUser);

        var loginResponse = new LoginResponseDTO(jwtToken, jwtService.getExpirationTime());

        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/forgotPassword")
    public void forgotPassword(@RequestParam String email) {
        tokenService.createPasswordResetToken(email);
    }

    @PostMapping("/checkResetPassword")
    public ResponseEntity<Boolean> checkResetPassword(@RequestParam String email, @RequestParam String token) {
        boolean isValid = tokenService.validateToken(email, token);
        return ResponseEntity.ok(isValid);
    }

    @PatchMapping()
    public ResponseEntity<String> updatePassword(@RequestParam String email, @RequestParam String token, @RequestParam String newPassword) {
        boolean isValid = tokenService.validateToken(email, token);
        if (isValid) {
            userService.updatePassword(email, newPassword);
            return ResponseEntity.ok("Password updated successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid or expired token.");
        }
    }
}
