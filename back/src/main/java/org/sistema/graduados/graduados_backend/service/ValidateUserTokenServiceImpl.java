package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Tokens.ValidateUserToken;
import org.sistema.graduados.graduados_backend.repository.interfaces.CreateUserTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialExpiredException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class ValidateUserTokenServiceImpl implements ValidateUserTokenService {
    private final CreateUserTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;

    public ValidateUserTokenServiceImpl(CreateUserTokenRepository tokenRepository,
                                        UserRepository userRepository,
                                        EmailService emailService) {
        this.tokenRepository = tokenRepository;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    private static final int CODE_LENGTH = 6;
    private static final SecureRandom random = new SecureRandom();

    public void createUserValidationToken(String email) {
        var user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            return;
        }
        String token = generateRandomCode(); // Solve duplicated code smell
        ValidateUserToken validateToken = new ValidateUserToken();
        validateToken.setEmail(email);
        validateToken.setToken(token);
        validateToken.setExpiryDate(LocalDateTime.now().plusDays(10));
        validateToken.setAlreadyUsed(false);
        tokenRepository.save(validateToken);
        emailService.sendUserValidationEmail(email, user.get().getFullName(), token);
    }

    public boolean validateToken(String email, String token) {
        Optional<ValidateUserToken> resetToken = tokenRepository.findFirstByEmailOrderByExpiryDateDesc(email);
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
        int bound = (int) Math.pow(10, ValidateUserTokenServiceImpl.CODE_LENGTH);
        int code = random.nextInt(bound);
        return String.format("%0" + ValidateUserTokenServiceImpl.CODE_LENGTH + "d", code);
    }
    @Override
    public String obtainEmail(String token) {
        Optional<ValidateUserToken> resetToken = tokenRepository.findFirstByTokenOrderByExpiryDateDesc(token);

        var resetTokenFound = resendMailIfTokenExpired(resetToken);

        return resetTokenFound.getEmail();
    }

    @Override
    public ValidateUserToken resendMailIfTokenExpired(Optional<ValidateUserToken> resetToken) {
        if(resetToken.isEmpty()){
            throw new NoSuchElementException("Token not found");
        }

        if(!resetToken.get().getExpiryDate().isAfter(LocalDateTime.now())) {
            createUserValidationToken(resetToken.get().getEmail());
            throw new CredentialsExpiredException("Token expired");
        }

        return resetToken.get();
    }
}
