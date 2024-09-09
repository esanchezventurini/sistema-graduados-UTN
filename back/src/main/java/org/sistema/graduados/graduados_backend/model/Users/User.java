package org.sistema.graduados.graduados_backend.model.Users;

import jakarta.validation.constraints.Email;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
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

    private DocumentType documentType;

    private String documentValue;

    private Boolean admin;

    private String userLinkedInId;

    private String urlUserLinkedIn;

    private LocalDate dateOfBirth;

    private String phone;

    private Country nationality;

    private Boolean livesAbroad;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    private boolean validatedMail;

    private boolean validatedDocumentIdentifier;

    private boolean pendingApprove;

    public User() {}

    public User(String firstName, String lastName, String email, String password, boolean admin) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.admin = admin;
    }

    public User(String firstName, String lastName, String picture, String email,DocumentType documentType,
                String documentValue,String userLinkedInId,LocalDate dateOfBirth, String phone,
                Country nationality, Boolean livesAbroad,List<EducationalHistory> educationalHistories,
                List<WorkHistory> workHistories, Boolean pendingApprove,
                ,String urlUserLinkedIn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.picture = picture;
        this.email = email;
        this.documentType = documentType;
        this.documentValue = documentValue;
        this.userLinkedInId = userLinkedInId;
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.nationality = nationality;
        this.livesAbroad = livesAbroad;
        this.educationalHistories = educationalHistories;
        this.workHistories = workHistories;
        this.admin= false;
        this.validatedMail = false;
        this.validatedDocumentIdentifier = false;
        this.pendingApprove = pendingApprove;
        this.urlUserLinkedIn=urlUserLinkedIn;
    }

    public User(String firstName, String lastName, String picture, String email, String userLinkedInId,String urlUserLinkedIn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.picture = picture;
        this.email = email;
        this.documentType = DocumentType.Otro;
        this.documentValue = "";
        this.userLinkedInId = userLinkedInId;
        this.educationalHistories = new ArrayList<>();
        this.workHistories = new ArrayList<>();
        this.admin= false;
        this.validatedMail = false;
        this.urlUserLinkedIn=urlUserLinkedIn;
    }

    public Boolean isRegisterComplete() {
        var firstNameOk = firstName != null && !firstName.trim().isEmpty();
        var lastNameOk = lastName != null && !lastName.trim().isEmpty();
        var emailOk = email != null && !email.trim().isEmpty();
        var dniOk = documentType != null && documentValue != null && !documentValue.trim().isEmpty();
        var phoneOk = phone != null && !phone.trim().isEmpty();

        return firstNameOk && lastNameOk && emailOk && dniOk && phoneOk && dateOfBirth != null && nationality != null
             && livesAbroad != null && !workHistories.isEmpty() && !educationalHistories.isEmpty();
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

    public void setPendingApprove(Boolean pendingApprove) {
        this.pendingApprove = pendingApprove;
    }

    public Boolean getPendingApprove() {
        return pendingApprove;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (admin) {
            return Collections.singleton(new SimpleGrantedAuthority("ADMIN"));
        } else {
            return Collections.emptyList();
        }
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

    public Country getNationality() {
        return nationality;
    }

    public void setNationality(Country nationality) {
        this.nationality = nationality;
    }

    public Boolean getLivesAbroad() { return livesAbroad; }

    public void setLivesAbroad(Boolean livesAbroad) { this.livesAbroad = livesAbroad; }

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

    public DocumentType getDocumentType() {
        return documentType;
    }

    public void setDocumentType(DocumentType documentType) {
        this.documentType = documentType;
    }

    public String getDocumentValue() {
        return documentValue;
    }

    public void setDocumentValue(String documentValue) {
        this.documentValue = documentValue;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }

    public boolean isValidatedMail() {
        return validatedMail;
    }

    public void setValidatedMail(boolean validatedMail) {
        this.validatedMail = validatedMail;
    }

    public boolean isValidatedDocumentIdentifier() {
        return validatedDocumentIdentifier;
    }

    public void setValidatedDocumentIdentifier(boolean validatedDocumentIdentifier) {
        this.validatedDocumentIdentifier = validatedDocumentIdentifier;
    }

    public String getUrlUserLinkedIn() {
        return urlUserLinkedIn;
    }

    public void setUrlUserLinkedIn(String urlUserLinkedIn) {
        this.urlUserLinkedIn = urlUserLinkedIn;
    }
}
