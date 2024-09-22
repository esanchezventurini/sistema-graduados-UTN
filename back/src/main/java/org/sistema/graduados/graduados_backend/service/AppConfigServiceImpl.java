package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.sistema.graduados.graduados_backend.model.Tokens.CredentialToken;
import org.sistema.graduados.graduados_backend.repository.interfaces.AppConfigRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.AppConfigService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateCredentialService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Optional;

@AllArgsConstructor
@Service
public class AppConfigServiceImpl implements AppConfigService {

    private final AppConfigRepository appConfigRepository;

    public AppConfig getCurrentConfig() {
        return appConfigRepository.findFirstByIsCurrentIsTrue();
    }

    public AppConfig createNewConfig(NewConfigDTO newConfigDTO) {
        var currentConfig = appConfigRepository.findFirstByIsCurrentIsTrue();
        if (currentConfig != null) {
            currentConfig.setIsCurrent(false);
            appConfigRepository.save(currentConfig);
        }

        var newConfig = new AppConfig(newConfigDTO.getUniversity(), newConfigDTO.getCareers(), newConfigDTO.getLogo());
        appConfigRepository.save(newConfig);
        return newConfig;
    }
}
