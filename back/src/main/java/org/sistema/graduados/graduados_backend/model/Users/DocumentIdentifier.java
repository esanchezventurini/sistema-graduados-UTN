package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "documentIdentifier")
public class DocumentIdentifier {
    @Id
    private ObjectId id;
    private DocumentType type;
    private String number;

    public DocumentIdentifier(DocumentType type, String number) {
        this.type = type;
        this.number = number;
    }
}
