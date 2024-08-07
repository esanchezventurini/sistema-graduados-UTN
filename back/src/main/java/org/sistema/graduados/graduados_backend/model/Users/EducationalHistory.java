package org.sistema.graduados.graduados_backend.model.Users;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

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

    public EducationalHistory() {
    }

    public EducationalHistory(String degree, String school, LocalDate startDate, LocalDate endDate, Country country, String areaOfStudy) {
        this.degree = degree;
        this.school = school;
        this.startDate = startDate;
        this.endDate = endDate;
        this.country = country;
        this.areaOfStudy = areaOfStudy;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public String getAreaOfStudy() {
        return areaOfStudy;
    }

    public void setAreaOfStudy(String areaOfStudy) {
        this.areaOfStudy = areaOfStudy;
    }
}
