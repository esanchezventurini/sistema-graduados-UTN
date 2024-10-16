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
@Document(collection = "abilities")
public class Ability {
    @Id
    private ObjectId id;
    private Area area;
    private String ability;

    public Ability(String ability) {
        this.ability = ability;
    }
}

