package org.sistema.graduados.graduados_backend.dto.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;

import java.time.LocalDate;
import java.util.List;

public class RegisterUserDTO {
    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, max = 40)
    private String password;

    @NotBlank
    private String documentType;

    @NotBlank
    private String documentValue;

    private String picture;

    @NotNull
    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 6, max = 20)
    private String phone;

    @NotNull
    private Country nationality;

    @NotNull
    private Boolean livesAbroad;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    @NotNull
    private Boolean pendingApprove;

    private String urlUserLinkedIn;

    public @NotBlank String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank String firstName) {
        this.firstName = firstName;
    }

    public @NotBlank String getLastName() {
        return lastName;
    }

    public void setLastName(@NotBlank String lastName) {
        this.lastName = lastName;
    }

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank @Size(min = 8, max = 40) String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank @Size(min = 8, max = 40) String password) {
        this.password = password;
    }

    public @NotNull LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@NotNull LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public @NotBlank @Size(min = 6, max = 20) String getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank @Size(min = 6, max = 20) String phone) {
        this.phone = phone;
    }

    public @NotNull Country getNationality() {
        return nationality;
    }

    public void setNationality(@NotNull Country nationality) {
        this.nationality = nationality;
    }

    public @NotNull Boolean getLivesAbroad() {
        return livesAbroad;
    }

    public void setLivesAbroad(@NotNull Boolean livesAbroad) {
        this.livesAbroad = livesAbroad;
    }

    public List<EducationalHistory> getEducationalHistories() {
        return educationalHistories;
    }

    public void setEducationalHistories(List<EducationalHistory> educationalHistories) {
        this.educationalHistories = educationalHistories;
    }

    public List<WorkHistory> getWorkHistories() {
        return workHistories;
    }

    public void setWorkHistories(List<WorkHistory> workHistories) {
        this.workHistories = workHistories;
    }

    public @NotBlank String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(@NotBlank String documentType) {
        this.documentType = documentType;
    }

    public @NotBlank String getDocumentValue() {
        return documentValue;
    }

    public void setDocumentValue(@NotBlank String documentValue) {
        this.documentValue = documentValue;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getUrlUserLinkedIn() {
        return urlUserLinkedIn;
    }

    public void setUrlUserLinkedIn(String urlUserLinkedIn) {
        this.urlUserLinkedIn = urlUserLinkedIn;
    }

    public void setPendingApprove(@NotNull Boolean pendingApprove) {
        this.pendingApprove = pendingApprove;
    }

    public Boolean getPendingApprove() {
        return pendingApprove;
    }
}
