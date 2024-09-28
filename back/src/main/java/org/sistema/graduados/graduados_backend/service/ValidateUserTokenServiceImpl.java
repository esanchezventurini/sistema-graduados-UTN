package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.exception.Token.TokenInvalidOrExpiredException;
import org.sistema.graduados.graduados_backend.exception.Token.TokenNoFoundException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Tokens.ValidateUserToken;
import org.sistema.graduados.graduados_backend.repository.interfaces.CreateUserTokenRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateUserTokenService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ValidateUserTokenServiceImpl implements ValidateUserTokenService {
    private final CreateUserTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private static final int CODE_LENGTH = 6;
    private static final SecureRandom random = new SecureRandom();

    public void createUserValidationToken(String email) {
        var user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            throw new UserNotFoundException("User not found");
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
                && !resetToken.get().isAlreadyUsed()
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
            throw new TokenNoFoundException("Token not found");
        }

        if(!resetToken.get().getExpiryDate().isAfter(LocalDateTime.now())) {
            createUserValidationToken(resetToken.get().getEmail());
            throw new TokenInvalidOrExpiredException("Token expired");
        }

        return resetToken.get();
    }
}
