package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@NoArgsConstructor
@Getter
@Setter
@Document(collection = "workHistory")
public class WorkHistory {
    @Id
    private ObjectId id;

    private String employerName;

    private JobTitle jobTitle;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean currentJob;

    private Country employerCountry;

    private String description;

    private Set<Ability> abilities = Collections.emptySet();

    public Set<String> getAbilitiesNames() {
        return abilities.stream().map(Ability::getAbility).collect(Collectors.toSet());
    }

    public String getJobTitleName() {
        return jobTitle.getPosition();
    }
}
