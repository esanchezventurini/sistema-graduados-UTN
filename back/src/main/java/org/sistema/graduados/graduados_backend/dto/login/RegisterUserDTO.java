package org.sistema.graduados.graduados_backend.dto.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.user.WorkHistoryDTO;
import org.sistema.graduados.graduados_backend.model.Country;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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
    @NotNull
    private Set<String> abilities;
    private List<EducationalHistoryDTO> educationalHistories;
    private List<WorkHistoryDTO> workHistories;
    private String urlUserLinkedIn;
}
