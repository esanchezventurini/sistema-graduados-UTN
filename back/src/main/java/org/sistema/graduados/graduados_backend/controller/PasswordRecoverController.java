package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.CheckResetPasswordDTO;
import org.sistema.graduados.graduados_backend.dto.UpdatePasswordDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.PasswordResetTokenService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/api/passwordRecover"
)
@CrossOrigin(origins = "http://localhost:3000")
public class PasswordRecoverController {
    private final UserService userService;
    private final PasswordResetTokenService tokenService;

    public PasswordRecoverController(UserService userService, PasswordResetTokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
    }

    @PostMapping("/forgotPassword")
    public void forgotPassword(@RequestParam String email) {
        tokenService.createPasswordResetToken(email);
    }

    @PostMapping("/checkResetPassword")
    public ResponseEntity<Boolean> checkResetPassword(@RequestBody CheckResetPasswordDTO checkResetPasswordDTO) {
        boolean isValid = tokenService.validateToken(checkResetPasswordDTO.getEmail(), checkResetPasswordDTO.getToken());
        return ResponseEntity.ok(isValid);
    }

    @PatchMapping()
    public ResponseEntity<String> updatePassword(@RequestBody UpdatePasswordDTO updatePasswordDTO) {
        boolean isValid = tokenService.validateToken(updatePasswordDTO.getEmail(), updatePasswordDTO.getToken());
        if (isValid) {
            userService.updatePassword(updatePasswordDTO.getEmail(), updatePasswordDTO.getNewPassword());
            tokenService.invalidateToken(updatePasswordDTO.getEmail(), updatePasswordDTO.getToken());
            return ResponseEntity.ok("Password updated successfully.");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid or expired token.");
        }
    }
}
