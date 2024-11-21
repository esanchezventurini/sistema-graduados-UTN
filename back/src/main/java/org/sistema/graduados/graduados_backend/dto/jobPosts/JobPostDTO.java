package org.sistema.graduados.graduados_backend.dto.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import org.sistema.graduados.graduados_backend.dto.user.BasicUserDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.Modality;
import org.sistema.graduados.graduados_backend.model.jobPosts.Salary;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Getter
public class JobPostDTO {
    private String title;
    private String description;
    private String companyLogo;
    private String company;
    private String location;
    private Modality modality;
    private Salary salary;
    private LocalDate finishDate;
    private Set<String> abilities;
    private final List<BasicUserDTO> applicants = new ArrayList<>();

    @Email
    private String contact;

    public JobPostDTO() {
    }

    public JobPostDTO(String title,
                      String description,
                      String companyLogo,
                      String company,
                      String location,
                      Modality modality,
                      Salary salary,
                      LocalDate finishDate,
                      Set<String> abilities,
                      String contact) {
        this.title = title;
        this.description = description;
        this.companyLogo = companyLogo;
        this.company = company;
        this.location = location;
        this.modality = modality;
        this.salary = salary;
        this.finishDate = finishDate;
        this.abilities = abilities;
        this.contact = contact;
    }
}
