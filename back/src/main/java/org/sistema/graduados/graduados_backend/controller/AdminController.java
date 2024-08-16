package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(
        path = "/api/admin"
)
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {
    private final UserService userService;

    @Autowired
    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping()
    ResponseEntity<List<AdminUserResponseDTO>> getAllAdminUsers() {
        var adminUsers = userService.getAdminUsers();

        return ResponseEntity.ok(adminUsers);
    }

    @PostMapping()
    ResponseEntity<AdminUserResponseDTO> createAdminUser(@RequestBody CreateAdminUserDTO adminUser) {
        var adminUsers = userService.createAdminUser(adminUser);

        return ResponseEntity.ok(adminUsers);
    }

    @DeleteMapping("/{userId}")
    ResponseEntity<Void> deleteAdminUser(@PathVariable String userId) {
        userService.deleteAdminUser(userId);

        return ResponseEntity.ok().build();
    }
}
