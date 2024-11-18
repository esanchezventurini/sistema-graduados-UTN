package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.Test;

import org.sistema.graduados.graduados_backend.dto.appConfig.NewConfigDTO;
import org.sistema.graduados.graduados_backend.exception.NewConfigNoAdminException;
import org.sistema.graduados.graduados_backend.model.Config.AppConfig;
import org.sistema.graduados.graduados_backend.repository.interfaces.AppConfigRepository;
import org.sistema.graduados.graduados_backend.service.AppConfigServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.mock;

@SpringBootTest
@ActiveProfiles("test")
public class AppConfigServiceImplTest {



    @Test
    public void testGetCurrentConfig() {
        AppConfig expectedConfig = new AppConfig();
        expectedConfig.setUniversity("Test University");
        AppConfigRepository appConfigRepository = mock(AppConfigRepository.class);
        UserService userService= mock(UserService.class);
        AppConfigServiceImpl appConfigService = new AppConfigServiceImpl(appConfigRepository, userService);



        when(appConfigRepository.findFirstByIsCurrentIsTrue()).thenReturn(expectedConfig);

        AppConfig actualConfig = appConfigService.getCurrentConfig();

        assertNotNull(actualConfig, "The actual config should not be null");
        assertEquals(expectedConfig, actualConfig);
        verify(appConfigRepository, times(1)).findFirstByIsCurrentIsTrue();
    }

    @Test
    public void testCreateNewConfig_AdminUser() {
        NewConfigDTO newConfigDTO = new NewConfigDTO("University", List.of("Careers"), "Logo","email@gmail.com");
        AppConfig currentConfig = new AppConfig();
        currentConfig.setIsCurrent(true);
        AppConfigRepository appConfigRepository = mock(AppConfigRepository.class);
        UserService userService= mock(UserService.class);
        AppConfigServiceImpl appConfigService = new AppConfigServiceImpl(appConfigRepository, userService);



        when(userService.currentUserIsAdmin()).thenReturn(true);
        when(appConfigRepository.findFirstByIsCurrentIsTrue()).thenReturn(currentConfig);

        AppConfig newConfig = appConfigService.createNewConfig(newConfigDTO);

        assertFalse(currentConfig.getIsCurrent());
        assertEquals(newConfigDTO.getUniversity(), newConfig.getUniversity());
        assertEquals(newConfigDTO.getCareers(), newConfig.getCareers());
        assertEquals(newConfigDTO.getLogo(), newConfig.getLogo());
        verify(appConfigRepository, times(1)).save(currentConfig);
        verify(appConfigRepository, times(1)).save(newConfig);
    }

    @Test
    public void testCreateNewConfig_NonAdminUser() {
        AppConfigRepository appConfigRepository = mock(AppConfigRepository.class);
        UserService userService= mock(UserService.class);
        AppConfigServiceImpl appConfigService = new AppConfigServiceImpl(appConfigRepository, userService);


        NewConfigDTO newConfigDTO = new NewConfigDTO("University", List.of("Careers"), "Logo","email@gmail.com");

        when(userService.currentUserIsAdmin()).thenReturn(false);

        assertThrows(NewConfigNoAdminException.class, () -> appConfigService.createNewConfig(newConfigDTO));
        verify(appConfigRepository, never()).save(any(AppConfig.class));
    }
}