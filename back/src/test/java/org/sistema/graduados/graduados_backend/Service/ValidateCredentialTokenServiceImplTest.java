package org.sistema.graduados.graduados_backend.Service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.service.ValidateCredentialTokenServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class ValidateCredentialTokenServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ValidatedCredentialRepository validatedCredentialRepository;

    @InjectMocks
    private ValidateCredentialTokenServiceImpl validateCredentialTokenService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        validateCredentialTokenService = new ValidateCredentialTokenServiceImpl(userRepository, validatedCredentialRepository);
    }

    @Test
    public void testCreateTokenCredential_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> validateCredentialTokenService.createTokenCredential("userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testCreateTokenCredential_Success() {
        User user = new User();
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));

        String token = validateCredentialTokenService.createTokenCredential("userId");

        assertNotNull(token);
        assertEquals(6, token.length());
        verify(userRepository, times(1)).findById("userId");
    }
}