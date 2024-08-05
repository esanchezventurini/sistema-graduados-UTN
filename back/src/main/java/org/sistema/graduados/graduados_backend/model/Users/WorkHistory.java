package org.sistema.graduados.graduados_backend.model.Users;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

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

    public WorkHistory() {
    }

    public WorkHistory(String employerName, String jobTitle, LocalDate startDate, LocalDate endDate, Boolean currentJob, Country employerCountry, String description) {
        this.employerName = employerName;
        this.jobTitle = jobTitle;
        this.startDate = startDate;
        this.endDate = endDate;
        this.currentJob = currentJob;
        this.employerCountry = employerCountry;
        this.description = description;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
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

    public Boolean getCurrentJob() {
        return currentJob;
    }

    public void setCurrentJob(Boolean currentJob) {
        this.currentJob = currentJob;
    }

    public Country getEmployerCountry() {
        return employerCountry;
    }

    public void setEmployerCountry(Country employerCountry) {
        this.employerCountry = employerCountry;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
