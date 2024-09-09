package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.sistema.graduados.graduados_backend.configuration.JwtService;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.RegisterUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.DocumentIdentifier;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.service.interfaces.*;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceRequest;
import org.sistema.graduados.graduados_backend.dto.verifyAccountExistence.VerifyAccountExistenceResponse;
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
    private final LoginResponseFactory loginResponseFactory;

    @Autowired
    public AuthController(UserService userService,
                          JwtService jwtService,
                          AuthenticationService authenticationService,
                          ValidateUserTokenService tokenService,
                          BlacklistService blacklistService, LoginResponseFactory loginResponseFactory) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
        this.tokenService = tokenService;
        this.blacklistService = blacklistService;
        this.loginResponseFactory = loginResponseFactory;
    }

    @GetMapping()
    public ResponseEntity<VerifyAccountExistenceResponse> verifyExistence(VerifyAccountExistenceRequest request) {
        return ResponseEntity.ok(userService.verifyExistence(request.getEmail(),
                new DocumentIdentifier(DocumentType.valueOf(request.getDocumentType()),
                        request.getDocumentValue())));
    }

    @PostMapping()
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid RegisterUserDTO user) {
        UserResponseDTO userResponse = userService.createUser(user);
        if (!userResponse.getPendingApprove()) {
            tokenService.createUserValidationToken(userResponse.getEmail());
        }
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        var authenticatedUser = authenticationService.authenticate(loginUserDto);

        var loginResponse = loginResponseFactory.createLoginResponse(authenticatedUser);

        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String token) {
        blacklistService.addToBlacklist(token);
        return ResponseEntity.ok().build();
    }
}
