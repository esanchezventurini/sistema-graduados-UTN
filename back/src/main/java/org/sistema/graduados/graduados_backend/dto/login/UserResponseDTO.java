package org.sistema.graduados.graduados_backend.dto.login;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;

import java.time.LocalDate;
import java.util.List;

public class UserResponseDTO {
    private String id;

    private String firstName;

    private String lastName;

    private String picture;

    private String email;

    private String  documentType;

    private String documentValue;

    private Boolean admin;

    private String userLinkedinId;

    private String urlUserLinkedIn;

    private LocalDate dateOfBirth;

    private String phone;

    private Country nationality;

    private Boolean livesAbroad;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    private Boolean isValidated;

    private Boolean pendingApprove;

    public String getId() { return this.id; }

    public void setId(ObjectId id) { this.id = id.toString(); }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserLinkedinId() {
        return userLinkedinId;
    }

    public void setUserLinkedinId(String userLinkedinId) {
        this.userLinkedinId = userLinkedinId;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Country getNationality() {
        return nationality;
    }

    public void setNationality(Country nationality) {
        this.nationality = nationality;
    }

    public Boolean getLivesAbroad() {
        return livesAbroad;
    }

    public void setLivesAbroad(Boolean livesAbroad) {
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

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getDocumentValue() {
        return documentValue;
    }

    public void setDocumentValue(String documentValue) {
        this.documentValue = documentValue;
    }

    public boolean isAdmin() {
        return admin;
    }

    public void setAdmin(boolean admin) {
        this.admin = admin;
    }

    public Boolean getValidated() {
        return isValidated;
    }

    public void setValidated(Boolean validated) {
        isValidated = validated;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }

    public String getUrlUserLinkedIn() {
        return urlUserLinkedIn;
    }

    public void setUrlUserLinkedIn(String urlUserLinkedIn) {
        this.urlUserLinkedIn = urlUserLinkedIn;
    }

    public Boolean getPendingApprove() {
        return pendingApprove;
    }

    public void setPendingApprove(Boolean pendingApprove) {
        this.pendingApprove = pendingApprove;
    }
}