package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;

@NoArgsConstructor
@Getter
@Setter
@Document(collection = "workHistory")
public class WorkHistory {
    @Id
    private ObjectId id;

    private String employerName;

    private String jobTitle;

    private LocalDate startDate;

    private LocalDate endDate;

    private Boolean currentJob;

    private Country employerCountry;

    private String description;

    private Set<String> abilities = Collections.emptySet();
}
