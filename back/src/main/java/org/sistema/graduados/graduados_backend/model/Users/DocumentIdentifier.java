package org.sistema.graduados.graduados_backend.model.Users;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "documentIdentifier")
public class DocumentIdentifier {
    @Id
    private ObjectId id;
    private DocumentType type;
    private String number;

    public DocumentIdentifier() {
    }

    public DocumentIdentifier(DocumentType type, String number) {
        this.type = type;
        this.number = number;
    }

    public DocumentType getType() {
        return type;
    }

    public void setType(DocumentType type) {
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
