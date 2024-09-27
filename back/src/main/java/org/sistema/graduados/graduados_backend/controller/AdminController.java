package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.admin.AdminUserResponseDTO;
import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@RestController
@RequestMapping(
        path = "/api/admin"
)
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
        log.info("Request to create admin user");
        var adminUsers = userService.createAdminUser(adminUser);
        log.info("Admin user created successfully");
        return ResponseEntity.ok(adminUsers);
    }

    @DeleteMapping("/{userId}")
    ResponseEntity<Void> deleteAdminUser(@PathVariable String userId) {
        log.info("Request to delete admin user with id: {}", userId);
        userService.deleteAdminUser(userId);
        log.info("Admin user with id {} deleted successfully",userId);

        return ResponseEntity.ok().build();
    }
}
