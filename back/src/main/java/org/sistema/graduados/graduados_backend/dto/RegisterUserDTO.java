package org.sistema.graduados.graduados_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.sistema.graduados.graduados_backend.model.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.WorkHistory;

import java.time.LocalDate;
import java.util.List;

public class RegisterUserDTO {
    @NotNull
    private String firstName;

    @NotNull
    private String lastName;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, max = 40)
    private String password;

    @NotBlank
    @Size(min = 8, max = 8)
    private LocalDate dateOfBirth;

    @NotBlank
    @Size(min = 8, max = 10)
    private Integer phone;

    @NotBlank
    private String region;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    public @NotNull String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotNull String firstName) {
        this.firstName = firstName;
    }

    public @NotNull String getLastName() {
        return lastName;
    }

    public void setLastName(@NotNull String lastName) {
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

    public @NotBlank @Size(min = 8, max = 8) LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(@NotBlank @Size(min = 8, max = 8) LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public @NotBlank @Size(min = 8, max = 10) Integer getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank @Size(min = 8, max = 10) Integer phone) {
        this.phone = phone;
    }

    public @NotBlank String getRegion() {
        return region;
    }

    public void setRegion(@NotBlank String region) {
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
