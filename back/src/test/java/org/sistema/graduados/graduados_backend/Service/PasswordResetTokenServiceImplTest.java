package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Tokens.PasswordResetToken;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.repository.interfaces.PasswordResetTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.PasswordResetTokenServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class PasswordResetTokenServiceImplTest {

    @Mock
    private PasswordResetTokenRepository tokenRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private PasswordResetTokenServiceImpl passwordResetTokenService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        passwordResetTokenService = new PasswordResetTokenServiceImpl(tokenRepository, userRepository, emailService);
    }

    @Test
    public void testCreatePasswordResetToken_UserNotFound() {
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> passwordResetTokenService.createPasswordResetToken("test@example.com"));

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(emailService, times(0)).sendPasswordResetEmail(anyString(), anyString(), anyString());
    }

    @Test
    public void testCreatePasswordResetToken_Success() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setFirstName("Test");
        user.setLastName("User");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));

        passwordResetTokenService.createPasswordResetToken("test@example.com");

        verify(userRepository, times(1)).findByEmail("test@example.com");
        verify(emailService, times(1)).sendPasswordResetEmail(eq("test@example.com"), eq("Test User"), anyString());
        verify(tokenRepository, times(1)).save(any(PasswordResetToken.class));
    }

    @Test
    public void testValidateToken_Success() {
        PasswordResetToken token = new PasswordResetToken();
        token.setToken("123456");
        token.setExpiryDate(LocalDateTime.now().plusMinutes(10));
        token.setAlreadyUsed(false);
        when(tokenRepository.findFirstByOrderByExpiryDateDesc(anyString())).thenReturn(Optional.of(token));

        boolean result = passwordResetTokenService.validateToken("test@example.com", "123456");

        assertTrue(result);
        verify(tokenRepository, times(1)).findFirstByOrderByExpiryDateDesc("test@example.com");
    }

    @Test
    public void testValidateToken_Failure() {
        PasswordResetToken token = new PasswordResetToken();
        token.setToken("123456");
        token.setExpiryDate(LocalDateTime.now().minusMinutes(10));
        token.setAlreadyUsed(false);
        when(tokenRepository.findFirstByOrderByExpiryDateDesc(anyString())).thenReturn(Optional.of(token));

        boolean result = passwordResetTokenService.validateToken("test@example.com", "123456");

        assertFalse(result);
        verify(tokenRepository, times(1)).findFirstByOrderByExpiryDateDesc("test@example.com");
    }

    @Test
    public void testInvalidateToken() {
        PasswordResetToken token = new PasswordResetToken();
        token.setToken("123456");
        token.setAlreadyUsed(false);
        when(tokenRepository.findFirstByEmailAndTokenOrderByExpiryDateDesc(anyString(), anyString())).thenReturn(Optional.of(token));

        passwordResetTokenService.invalidateToken("test@example.com", "123456");

        assertTrue(token.isAlreadyUsed());
        verify(tokenRepository, times(1)).findFirstByEmailAndTokenOrderByExpiryDateDesc("test@example.com", "123456");
        verify(tokenRepository, times(1)).save(token);
    }
}