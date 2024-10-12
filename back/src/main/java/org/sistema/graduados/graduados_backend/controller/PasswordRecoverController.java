package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.resetPassword.CheckResetPasswordDTO;
import org.sistema.graduados.graduados_backend.dto.resetPassword.UpdatePasswordDTO;
import org.sistema.graduados.graduados_backend.exception.Token.TokenInvalidOrExpiredException;
import org.sistema.graduados.graduados_backend.service.interfaces.PasswordResetTokenService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(
        path = "/api/passwordRecover"
)
public class PasswordRecoverController {
    private final UserService userService;
    private final PasswordResetTokenService tokenService;
    private final ValidateUserTokenService tokenServiceUser;


    public PasswordRecoverController(UserService userService, PasswordResetTokenService tokenService, ValidateUserTokenService tokenServiceUser) {
        this.userService = userService;
        this.tokenService = tokenService;
        this.tokenServiceUser = tokenServiceUser;
    }

    @PostMapping("/forgotPassword")
    public void forgotPassword(@RequestParam String email) {
        log.info("Request to recover password");
        tokenService.createPasswordResetToken(email.toLowerCase());
        log.info("Password recovery email sent successfully");

    }

    @PostMapping("/checkResetPassword")
    public ResponseEntity<Boolean> checkResetPassword(@RequestBody CheckResetPasswordDTO checkResetPasswordDTO) {
        log.info("Request to check reset password token");
        boolean isValid = tokenService.validateToken(checkResetPasswordDTO.getEmail().toLowerCase(), checkResetPasswordDTO.getToken());
        log.info("Reset password token checked successfully");
        return ResponseEntity.ok(isValid);
    }

    @PatchMapping()
    public ResponseEntity<String> updatePassword(@RequestBody UpdatePasswordDTO updatePasswordDTO) {
        log.info("Request to update password");
        boolean isValid = tokenService.validateToken(updatePasswordDTO.getEmail().toLowerCase(), updatePasswordDTO.getToken());
        if (!isValid) {
            throw new TokenInvalidOrExpiredException("Invalid or expired token.");
        }
        userService.updatePassword(updatePasswordDTO.getEmail().toLowerCase(), updatePasswordDTO.getNewPassword());
        tokenService.invalidateToken(updatePasswordDTO.getEmail().toLowerCase(), updatePasswordDTO.getToken());
        log.info("Password updated successfully");
        return ResponseEntity.ok("Password updated successfully.");
    }

    @PostMapping("/activateUser")
    ResponseEntity<LoginResponseDTO> createUser(@RequestParam String token) {
        log.info("Request to activate user");
        String email = tokenServiceUser.obtainEmail(token);
        var response = userService.updateValidation(email);
        tokenServiceUser.invalidateToken(email, token);
        log.info("User activated successfully");
        return ResponseEntity.ok(response);
    }
}
