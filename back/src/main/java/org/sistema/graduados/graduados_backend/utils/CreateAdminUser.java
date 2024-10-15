package org.sistema.graduados.graduados_backend.utils;

import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.AbilitiesServiceImpl;
import org.sistema.graduados.graduados_backend.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Profile("!test")
public class CreateAdminUser implements CommandLineRunner {
    @Autowired
    UserServiceImpl userService;
    @Autowired
    UserRepository userRepository;

    @Autowired
    AbilitiesServiceImpl abilitiesService;

    @Override
    public void run(String... args) throws IOException {
        String email="admin@gmail.com";
        String password= "admin";
        var userMailExists = userRepository.findByEmail(email);
        if (userMailExists.isEmpty()) {
            var adminUser = new CreateAdminUserDTO("Root", "Admin", email, password);
            userService.createAdminUser(adminUser);
        }
        abilitiesService.deleteAllAbilities();
        abilitiesService.readAndSaveAbilitiesFromExcel();
    }
}
