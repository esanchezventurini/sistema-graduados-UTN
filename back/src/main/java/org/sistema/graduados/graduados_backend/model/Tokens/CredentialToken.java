package org.sistema.graduados.graduados_backend.model.Tokens;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "credentialTokens")
public class CredentialToken {
    @Id
    private ObjectId id;
    private String userId;
    private String token;
}
