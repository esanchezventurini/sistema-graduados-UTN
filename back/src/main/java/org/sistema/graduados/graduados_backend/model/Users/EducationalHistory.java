package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "educationalHistory")
public class EducationalHistory {
    @Id
    private ObjectId id;

    private String degree;

    private String school;

    private LocalDate startDate;

    private LocalDate endDate;

    private Country country;

    private String areaOfStudy;

    private Set<Ability> abilities = Collections.emptySet();

    public Set<String> getAbilitiesNames() {
        return abilities.stream().map(Ability::getAbility).collect(Collectors.toSet());
    }
}
