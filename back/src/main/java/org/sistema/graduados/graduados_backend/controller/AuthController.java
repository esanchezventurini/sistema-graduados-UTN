package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.AuthenticationService;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceRequest;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
import org.sistema.graduados.graduados_backend.service.interfaces.BlacklistService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(
        path = "/api/auth"
)
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final UserService userService;
    private final AuthenticationService authenticationService;
    private final JwtService jwtService;
    private final ValidateUserTokenService tokenService;
    private final BlacklistService blacklistService;

    @Autowired
    public AuthController(UserService userService,
                          JwtService jwtService,
                          AuthenticationService authenticationService,
                          ValidateUserTokenService tokenService,
                          BlacklistService blacklistService) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.tokenService = tokenService;
        this.blacklistService = blacklistService;
    }

    @GetMapping()
    public ResponseEntity<VerifyAccountExistenceResponse> verifyExistence(VerifyAccountExistenceRequest request) {
        return ResponseEntity.ok(userService.verifyExistence(request.getEmail(), request.getDni()));
    }

    @PostMapping()
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid RegisterUserDTO user) {
        UserResponseDTO userResponse = userService.createUser(user);
        tokenService.createUserValidationToken(userResponse.getEmail());
        return ResponseEntity.ok(userResponse);

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        var authenticatedUser = authenticationService.authenticate(loginUserDto);


        String jwtToken = jwtService.generateToken(authenticatedUser);

        var loginResponse = new LoginResponseDTO(jwtToken, jwtService.getExpirationTime(),
                authenticatedUser.getPicture(), authenticatedUser.getFullName(),
                authenticatedUser.isValidated());

        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String token) {
        blacklistService.addToBlacklist(token);
        return ResponseEntity.ok().build();
    }
}
