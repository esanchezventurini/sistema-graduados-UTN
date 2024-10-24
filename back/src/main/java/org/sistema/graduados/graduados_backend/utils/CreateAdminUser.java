package org.sistema.graduados.graduados_backend.utils;

import org.sistema.graduados.graduados_backend.dto.admin.CreateAdminUserDTO;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.UserServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.AbilitiesService;
import org.sistema.graduados.graduados_backend.service.interfaces.CompaniesService;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Profile("!test")
public class CreateAdminUser implements CommandLineRunner {
    UserServiceImpl userService;

    UserRepository userRepository;

    JobPostService jobPostService;

    AbilitiesService abilitiesService;

    CompaniesService companiesService;

    @Autowired
    public CreateAdminUser(UserServiceImpl userService, UserRepository userRepository, JobPostService jobPostService,
                           AbilitiesService abilitiesService,CompaniesService companiesService) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.jobPostService = jobPostService;
        this.abilitiesService = abilitiesService;
        this.companiesService = companiesService;
    }


    @Override
    public void run(String... args) throws IOException {
        String email="admin@gmail.com";
        String password= "admin";
        var userMailExists = userRepository.findByEmail(email);
        if (userMailExists.isEmpty()) {
            var adminUser = new CreateAdminUserDTO("Root", "Admin", email, password);
            userService.createAdminUser(adminUser);
            userService.createExampleGraduates();
            userService.createExampleGraduates();
            userService.createExampleGraduates();

        }
        jobPostService.deleteAllJobTitles();
        jobPostService.readAndSaveJobTitleFromExcel();
        abilitiesService.deleteAllAbilities();
        abilitiesService.readAndSaveAbilitiesFromExcel();
        companiesService.deleteAllCompanies();
        companiesService.readAndSaveCompaniesFromExcel();
    }
}
