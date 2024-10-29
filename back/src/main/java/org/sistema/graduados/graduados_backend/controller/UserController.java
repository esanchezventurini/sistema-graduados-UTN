package org.sistema.graduados.graduados_backend.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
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

@Slf4j
@RestController
@RequestMapping(
        path = "/api/users"
)
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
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
        log.info("Request to get user with id {}", userId);
        var user = userService.getUserById(userId);
        log.info("User with id {} obtained successfully", userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/me")
    ResponseEntity<UserResponseDTO> authenticatedUser() {
        log.info("Request to get current user");
        var currentUser = userService.getCurrentUserWithAbilities();
        log.info("Current user obtained successfully");
        return ResponseEntity.ok(currentUser);
    }

    @PutMapping("/update")
    ResponseEntity<UserResponseDTO> updateUserInfo(@RequestBody @Valid UpdateUserDTO infoDTO) {
        log.info("Request to update user info");
        UserResponseDTO userResponseDTO = userService.updateUser(infoDTO);
        log.info("User info updated successfully");
        return ResponseEntity.ok(userResponseDTO);
    }

    @PostMapping("/validateDocumentIdentifier")
    ResponseEntity<Boolean> validateDocumentIdentifier(@RequestParam String documentType, @RequestParam String documentValue) {
        log.info("Request to validate document identifier");
        Boolean isValid = userService.validateDocumentIdentifier(DocumentType.valueOf(documentType), documentValue);
        log.info("Document identifier validated successfully");
        return ResponseEntity.ok(isValid);
    }

    @PostMapping("/validatePendingUser")
    ResponseEntity<Boolean> validatePendingUser(@RequestParam String documentType, @RequestParam String documentValue) {
        log.info("Request to validate pending user");
        Boolean isValidated = userService.validatePendingUser(DocumentType.valueOf(documentType), documentValue);
        log.info("Pending user validated successfully");
        return ResponseEntity.ok(isValidated);

    }

    @GetMapping("/pendingUsers")
    ResponseEntity<List<UserResponseDTO>> getPendingUsers() {
        log.info("Request to get pending users");
        List<UserResponseDTO> userResponseDTOS = userService.getPendingUsers();
        log.info("Pending users obtained successfully");
        return ResponseEntity.ok(userResponseDTOS);
    }

    @PatchMapping("/approve/{userId}")
    void approveUser(@PathVariable String userId) {
        log.info("Request to approve user with id {}", userId);
        var userResponse = userService.approveUser(userId);
        log.info("User with id {} approved successfully", userId);
    }

    @PatchMapping("/reject/{userId}")
    void rejectUser(@PathVariable String userId, @RequestBody RejectObjectDTO rejectObjectDTO) {
        log.info("Request to reject user with id {}", userId);
        userService.rejectUser(userId, rejectObjectDTO.getRejectionReason());
        log.info("User with id {} rejected successfully", userId);
    }

    @GetMapping("/graduates")
    ResponseEntity<List<UserResponseDTO>> getAllGraduates() {
        log.info("Request to get all graduates");
        var users = userService.getAllGraduates();
        log.info("All graduates obtained successfully");
        return ResponseEntity.ok(users);
    }

    @GetMapping("/credential/{userId}/{university}")
    ResponseEntity<CredentialResponseDTO> getCredential(@PathVariable String userId, @PathVariable String university) {
        log.info("Request to get credential for user with id {} from university {}", userId, university);
        CredentialResponseDTO credentialResponseDTO = userService.getCredential(userId, university);
        log.info("Credential obtained successfully");
        return ResponseEntity.ok(credentialResponseDTO);
    }

    @PostMapping("/exampleGraduates")
    void createExampleGraduates() {
        log.info("Request to create example graduates");
        userService.createExampleGraduates();
        log.info("Example graduates created successfully");
    }
}
