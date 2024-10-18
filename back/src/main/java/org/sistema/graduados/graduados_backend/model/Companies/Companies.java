package org.sistema.graduados.graduados_backend.model.Companies;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Setter
@Getter
@Document(collection = "companies")
public class Companies {
    @Id
    private ObjectId id;
    private String name;

    public Companies(String name) {
        this.name = name;
    }
}
