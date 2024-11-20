package org.sistema.graduados.graduados_backend.model.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.user.BasicUserDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@Document(collection = "jobPosts")
public class JobPost {
    @Id
    private String id;

    @Getter
    private String title;

    @Getter
    private String description;

    @Getter
    private String companyLogo;

    @Getter
    private String company;

    @Getter
    private String location;

    @Getter
    private Modality modality;

    @Getter
    private Salary salary;

    @Getter
    private LocalDate finishDate;

    @Getter
    private Set<String> abilities;

    @Getter
    @Setter
    private boolean active = true;

    @Getter
    @Email
    private String contact;

    @Getter
    private List<BasicUserDTO> applicants = new ArrayList<>();

    public void addApplicant(BasicUserDTO user) {
        this.applicants.add(user);
    }

    public void removeApplicantById(String userId) {
        this.applicants.removeIf(user -> user.getId().equals(userId));
    }
}
