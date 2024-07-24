package org.sistema.graduados.graduados_backend.dto;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.WorkHistory;

import java.time.LocalDate;
import java.util.List;

public class UserResponseDTO {
    private ObjectId id;

    private String firstName;

    private String lastName;

    private String picture;

    private String email;

    private String userLinkedinId;

    private LocalDate dateOfBirth;

    private Integer phone;

    private String region;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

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

    public Integer getPhone() {
        return phone;
    }

    public void setPhone(Integer phone) {
        this.phone = phone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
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
}