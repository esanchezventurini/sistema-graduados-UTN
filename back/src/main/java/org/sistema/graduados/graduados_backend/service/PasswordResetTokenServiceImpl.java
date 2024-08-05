package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Tokens.PasswordResetToken;
import org.sistema.graduados.graduados_backend.repository.interfaces.PasswordResetTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.PasswordResetTokenService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PasswordResetTokenServiceImpl implements PasswordResetTokenService {
    private final PasswordResetTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public PasswordResetTokenServiceImpl(PasswordResetTokenRepository tokenRepository,
                                         UserRepository userRepository,
                                         EmailService emailService) {
        this.tokenRepository = tokenRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    private static final int CODE_LENGTH = 6;
    private static final SecureRandom random = new SecureRandom();

    public void createPasswordResetToken(String email) {
        var user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            return;
        }

       String token=this.createToken(email);
        emailService.sendPasswordResetEmail(email, user.get().getFullName(), token);
    }

    public boolean validateToken(String email, String token) {
        Optional<PasswordResetToken> resetToken = tokenRepository.findFirstByOrderByExpiryDateDesc(email);
        return resetToken.isPresent()
                && resetToken.get().getToken().equals(token)
                && !resetToken.get().wasAlreadyUsed()
                && resetToken.get().getExpiryDate().isAfter(LocalDateTime.now());
    }

    public void invalidateToken(String email, String token) {
        var resetToken = tokenRepository.findFirstByEmailAndTokenOrderByExpiryDateDesc(email, token);
        if (resetToken.isPresent()) {
            var obtainedToken = resetToken.get();
            obtainedToken.setAlreadyUsed(true);
            tokenRepository.save(obtainedToken);
        }
    }

    private String generateRandomCode() {
        int bound = (int) Math.pow(10, PasswordResetTokenServiceImpl.CODE_LENGTH);
        int code = random.nextInt(bound);
        return String.format("%0" + PasswordResetTokenServiceImpl.CODE_LENGTH + "d", code);
    }

    public String createToken(String email){
        String token = generateRandomCode();
        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setEmail(email);
        resetToken.setToken(token);
        resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(10));
        resetToken.setAlreadyUsed(false);
        tokenRepository.save(resetToken);
        return token;
    }
}
