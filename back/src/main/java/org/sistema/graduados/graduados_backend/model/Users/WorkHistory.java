package org.sistema.graduados.graduados_backend.model.Users;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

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

    public WorkHistory(String employerName, String jobTitle, LocalDate startDate, LocalDate endDate, Boolean currentJob, Country employerCountry, String description) {
        this.employerName = employerName;
        this.jobTitle = jobTitle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.currentJob = currentJob;
        this.employerCountry = employerCountry;
        this.description = description;
    }
}
