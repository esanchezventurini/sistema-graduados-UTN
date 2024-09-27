package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Tokens.CredentialToken;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.ValidatedCredentialRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.ValidateCredentialService;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Optional;

@AllArgsConstructor
@Service
public class ValidateCredentialTokenServiceImpl implements ValidateCredentialService {

    private final UserRepository userRepository;
    private final ValidatedCredentialRepository validatedCredentialRepository;
    private static final int CODE_LENGTH = 6;
    private static final SecureRandom random = new SecureRandom();


    public String createTokenCredential(String userId) {
        var user = userRepository.findById(userId);

        if (user.isEmpty()) {
            throw new UserNotFoundException("User not found");
        }

        String token = this.generateRandomCode();
        CredentialToken credentialToken = new CredentialToken();
        credentialToken.setToken(token);
        credentialToken.setUserId(userId);
        validatedCredentialRepository.save(credentialToken);
        return token;
    }

    public boolean validateToken(String token) {
        Optional<CredentialToken> credentialToken = validatedCredentialRepository.findByToken(token);
        return credentialToken.isPresent();
    }

    private String generateRandomCode() {
        int bound = (int) Math.pow(10, ValidateCredentialTokenServiceImpl.CODE_LENGTH);
        int code = random.nextInt(bound);
        return String.format("%0" + ValidateCredentialTokenServiceImpl.CODE_LENGTH + "d", code);
    }
}
