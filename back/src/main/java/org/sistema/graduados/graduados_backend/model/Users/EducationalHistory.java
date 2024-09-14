package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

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

    public EducationalHistory(String degree, String school, LocalDate startDate, LocalDate endDate, Country country, String areaOfStudy) {
        this.degree = degree;
        this.school = school;
        this.startDate = startDate;
        this.endDate = endDate;
        this.country = country;
        this.areaOfStudy = areaOfStudy;
    }
}
