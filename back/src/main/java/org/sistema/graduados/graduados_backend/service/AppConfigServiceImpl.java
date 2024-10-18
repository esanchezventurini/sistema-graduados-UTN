package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.exception.NewConfigNoAdminException;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.sistema.graduados.graduados_backend.repository.interfaces.AppConfigRepository;

import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;

import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AppConfigServiceImpl implements AppConfigService {

    private final AppConfigRepository appConfigRepository;
    private final UserService userService;

    public AppConfig getCurrentConfig() {
        return appConfigRepository.findFirstByIsCurrentIsTrue();
    }

    public AppConfig createNewConfig(NewConfigDTO newConfigDTO) {
        var isAdmin = userService.currentUserIsAdmin();
        if (!isAdmin) throw new NewConfigNoAdminException("Only admins can create a new config");
        var currentConfig = appConfigRepository.findFirstByIsCurrentIsTrue();
        if (currentConfig != null) {
            currentConfig.setIsCurrent(false);
            appConfigRepository.save(currentConfig);
        }

        var newConfig = new AppConfig(newConfigDTO.getUniversity(), newConfigDTO.getCareers(), newConfigDTO.getLogo());
        appConfigRepository.save(newConfig);

        var oldUniversity = currentConfig != null ? currentConfig.getUniversity() : "";
        userService.updateUniversityGraduations(oldUniversity, newConfig.getUniversity());

        return newConfig;
    }
}
