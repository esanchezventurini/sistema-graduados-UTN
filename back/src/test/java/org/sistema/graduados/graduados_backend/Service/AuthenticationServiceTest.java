package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.sistema.graduados.graduados_backend.dto.login.LoginUserDTO;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.AuthenticationServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.mockito.Mockito.*;


@SpringBootTest
@ActiveProfiles("test")
public class AuthenticationServiceTest {


    @Test
    public void authenticatedThrowsExceptionWhenUserNotFound() {
        AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
        UserRepository userRepository = mock(UserRepository.class);
        AuthenticationServiceImpl authenticationService = new AuthenticationServiceImpl(userRepository,
                authenticationManager, null, null);
        LoginUserDTO loginUserDTO = new LoginUserDTO();
        loginUserDTO.setEmail("email");
        loginUserDTO.setPassword("password");
        when(authenticationManager.authenticate(any())).thenReturn(null);
        when(userRepository.findByEmail(loginUserDTO.getEmail())).thenReturn(Optional.empty());

        Assertions.assertThrows(UserNotFoundException.class, () -> authenticationService.authenticate(loginUserDTO));


    }
}
