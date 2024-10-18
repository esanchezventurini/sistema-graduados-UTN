package org.sistema.graduados.graduados_backend.model.Abilities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "jobTitles")
public class JobTitle {
    @Id
    private ObjectId id;
    private String sector;
    private String position;
    private Responsibility responsibilityLevel;
}
