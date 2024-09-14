package org.sistema.graduados.graduados_backend.model.Tokens;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "passwordResetTokens")
public class PasswordResetToken {
    @Id
    private ObjectId id;
    private String email;
    private String token;
    private LocalDateTime expiryDate;
    private boolean alreadyUsed;
}