package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import org.sistema.graduados.graduados_backend.dto.CredentialResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UpdateUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.posts.RejectObjectDTO;
import org.sistema.graduados.graduados_backend.model.Users.DocumentType;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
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

    private final ValidateUserTokenService tokenService;

    @Autowired
    public UserController(UserService userService, ValidateUserTokenService tokenService) {
        this.userService = userService; this.tokenService = tokenService;
    }

    @RequestMapping(
            method = RequestMethod.GET,
            produces = APPLICATION_JSON_VALUE
    )
    ResponseEntity<List<UserResponseDTO>> getUsers() {
        return ResponseEntity.ok(userService.getUsers());
    }

    @GetMapping("/{userId}")
    ResponseEntity<UserResponseDTO> getUserById(@PathVariable String userId) {
        var user = userService.getUserById(userId);

        return (user != null) ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @GetMapping("/me")
    ResponseEntity<UserResponseDTO> authenticatedUser() {
        var currentUser = userService.getCurrentUserDTO();

        return ResponseEntity.ok(currentUser);
    }

    @PutMapping("/update")
    ResponseEntity<UserResponseDTO> updateUserInfo(@RequestBody @Valid UpdateUserDTO infoDTO) {
        return ResponseEntity.ok(userService.updateUser(infoDTO));
    }

    //Endpoint para probar el token CSRF
    @PostMapping("/prueba")
    ResponseEntity<String> prueba() {
        return ResponseEntity.ok("Funciona bien");
    }

    @PostMapping("/validateDocumentIdentifier")
    ResponseEntity<Boolean> validateDocumentIdentifier(@RequestParam String documentType, @RequestParam String documentValue) {
        return ResponseEntity.ok(userService.validateDocumentIdentifier(DocumentType.valueOf(documentType), documentValue));
    }

    @PostMapping("/validatePendingUser")
    ResponseEntity<Boolean> validatePendingUser(@RequestParam String documentType, @RequestParam String documentValue) {
        return ResponseEntity.ok(userService.validatePendingUser(DocumentType.valueOf(documentType), documentValue));
    }

    @GetMapping("/pendingUsers")
    ResponseEntity<List<UserResponseDTO>> getPendingUsers() {
        return ResponseEntity.ok(userService.getPendingUsers());
    }

    @PatchMapping("/approve/{userId}")
    void approveUser(@PathVariable String userId) {
        var userResponse = userService.approveUser(userId);
        tokenService.createUserValidationToken(userResponse.getEmail());
    }

    @PatchMapping("/reject/{userId}")
    void rejectUser(@PathVariable String userId, @RequestBody RejectObjectDTO rejectObjectDTO) {
        userService.rejectUser(userId, rejectObjectDTO.getRejectionReason());
    }

    @GetMapping("/graduates")
    ResponseEntity<List<UserResponseDTO>> getAllGraduates() {
        var users = userService.getAllGraduates();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/credential/{userId}/{university}")
    ResponseEntity<CredentialResponseDTO> getCredential(@PathVariable String userId, @PathVariable String university) {
        return ResponseEntity.ok(userService.getCredential(userId,university));
    }
}
