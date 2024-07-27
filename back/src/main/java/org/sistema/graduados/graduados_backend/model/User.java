package org.sistema.graduados.graduados_backend.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Document(collection = "users")
public class User implements UserDetails {
    @Id
    private ObjectId id;

    private String firstName;

    private String lastName;

    private String picture;
    @Email
    private String email;

    private String password;

    private String dni;

    private Boolean admin;

    private String userLinkedInId;

    private LocalDate dateOfBirth;

    private String phone;

    private String region;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    public User() {}

    public User(String firstName, String lastName, String picture, String email, String dni,
                String userLinkedInId,LocalDate dateOfBirth, String phone, String region,
                List<EducationalHistory> educationalHistories, List<WorkHistory> workHistories) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.picture = picture;
        this.email = email;
        this.dni = dni;
        this.userLinkedInId = userLinkedInId;
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.region = region;
        this.educationalHistories = educationalHistories;
        this.workHistories = workHistories;
        this.admin= false;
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

    public @Email String getEmail() {
        return email;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public String getUserLinkedInId() {
        return userLinkedInId;
    }

    public void setUserLinkedInId(String userLinkedInId) {
        this.userLinkedInId = userLinkedInId;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

    public void setPassword(String password) {
        this.password = password;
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

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }
}
