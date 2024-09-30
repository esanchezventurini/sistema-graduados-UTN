package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
@RestController
@RequestMapping(
        path = "/api/auth"
)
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
        log.info("Request to verify existence of account");
        VerifyAccountExistenceResponse response = userService.verifyExistence(request.getEmail(),
                new DocumentIdentifier(DocumentType.valueOf(request.getDocumentType()),
                        request.getDocumentValue()));
        log.info("Account existence verified successfully");
        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid RegisterUserDTO user) {
        log.info("Request to register a new user");
        UserResponseDTO userResponse = userService.createUser(user);
        //if (!userResponse.getPendingApprove()) {
            tokenService.createUserValidationToken(userResponse.getEmail());
        //}
        log.info("User registered successfully");
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> authenticate(@RequestBody LoginUserDTO loginUserDto) {
        log.info("Request to authenticate user");
        var authenticatedUser = authenticationService.authenticate(loginUserDto);

        var loginResponse = loginResponseFactory.createLoginResponse(authenticatedUser);

        log.info("User authenticated successfully");
        return ResponseEntity.ok(loginResponse);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String token) {
        log.info("Request to logout user");
        blacklistService.addToBlacklist(token);
        log.info("User logged out successfully");
        return ResponseEntity.ok().build();
    }
}
