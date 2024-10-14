package org.sistema.graduados.graduados_backend.dto.login;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.Users.EducationalHistory;
import org.sistema.graduados.graduados_backend.model.Users.WorkHistory;

import java.time.LocalDate;
import java.util.List;
@Getter
@Setter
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

    public void setId(ObjectId id) { this.id = id.toString(); }

}