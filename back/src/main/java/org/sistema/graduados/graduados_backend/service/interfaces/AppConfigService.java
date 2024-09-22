package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.springframework.stereotype.Service;

@Service
public interface AppConfigService {
    AppConfig getCurrentConfig();
    AppConfig createNewConfig(NewConfigDTO newConfigDTO);
}
