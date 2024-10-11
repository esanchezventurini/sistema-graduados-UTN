package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Tokens.ValidateUserToken;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.CreateUserTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.ValidateUserTokenServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class ValidateUserTokenServiceImplTest {

    @Mock
    private CreateUserTokenRepository tokenRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private ValidateUserTokenServiceImpl validateUserTokenService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        validateUserTokenService = new ValidateUserTokenServiceImpl(tokenRepository, userRepository, emailService);
    }

    @Test
    public void testCreateUserValidationToken_UserNotFound() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> validateUserTokenService.createUserValidationToken("test@example.com"));

        verify(userRepository, times(1)).findByEmail("test@example.com");
    }

    @Test
    public void testCreateUserValidationToken_Success() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setFirstName("First");
        user.setLastName("Last");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));

        validateUserTokenService.createUserValidationToken("test@example.com");

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(tokenRepository, times(1)).save(any(ValidateUserToken.class));
        verify(emailService, times(1)).sendUserValidationEmail(eq("test@example.com"),
                eq("First Last"), anyString());
    }

    @Test
    public void testValidateToken_TokenNotFound() {
        when(tokenRepository.findFirstByEmailOrderByExpiryDateDesc("email")).thenReturn(Optional.empty());


            assertFalse(validateUserTokenService.validateToken("email","invalidToken"));


        verify(tokenRepository, times(1)).findFirstByEmailOrderByExpiryDateDesc("email");
    }

    @Test
    public void testValidateToken_TokenExpired() {
        ValidateUserToken token = new ValidateUserToken();
        token.setExpiryDate(LocalDateTime.now().minusMinutes(1));
        token.setToken("expiredToken");
        token.setAlreadyUsed(false);
        when(tokenRepository.findFirstByEmailOrderByExpiryDateDesc("email")).thenReturn(Optional.of(token));

           assertFalse(validateUserTokenService.validateToken("email","expiredToken"));


        verify(tokenRepository, times(1)).findFirstByEmailOrderByExpiryDateDesc("email");
    }

    @Test
    public void testValidateToken_Success() {
        ValidateUserToken token = new ValidateUserToken();
        token.setToken("validToken");
        token.setAlreadyUsed(false);
        token.setExpiryDate(LocalDateTime.now().plusMinutes(10));
        when(tokenRepository.findFirstByEmailOrderByExpiryDateDesc("email")).thenReturn(Optional.of(token));

        validateUserTokenService.validateToken("email","validToken");

        verify(tokenRepository, times(1)).findFirstByEmailOrderByExpiryDateDesc("email");
    }
}