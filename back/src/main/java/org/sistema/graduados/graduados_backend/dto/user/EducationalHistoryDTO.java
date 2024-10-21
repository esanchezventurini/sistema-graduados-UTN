package org.sistema.graduados.graduados_backend.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;

import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EducationalHistoryDTO {
    private ObjectId id;

    private String degree;

    private String school;

    private LocalDate startDate;

    private LocalDate endDate;

    private Country country;

    private String areaOfStudy;

    private Set<String> abilities = Collections.emptySet();
}
