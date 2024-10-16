package org.sistema.graduados.graduados_backend.dto.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.user.EducationalHistoryDTO;
import org.sistema.graduados.graduados_backend.dto.user.WorkHistoryDTO;
import org.sistema.graduados.graduados_backend.model.Country;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Getter
@Setter
public class UpdateUserDTO {
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    @Email
    @NotBlank
    private String email;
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
    private List<EducationalHistoryDTO> educationalHistories;
    private List<WorkHistoryDTO> workHistories;
    private String urlUserLinkedIn;
    private Boolean pendingApprove;
    private Set<String> abilities;
}
