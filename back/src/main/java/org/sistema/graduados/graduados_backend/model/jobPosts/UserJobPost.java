package org.sistema.graduados.graduados_backend.model.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.user.BasicUserDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Setter
@Getter
public class UserJobPost {
    @Id
    private String id;

    private String title;

    private String description;

    private String companyLogo;

    private String company;

    private String location;

    private Modality modality;

    private Salary salary;

    private LocalDate finishDate;

    private Set<String> abilities;

    private boolean active = true;

    private List<BasicUserDTO> applicants;

    @Email
    private String contact;

    private boolean userApplied = false;

    private Set<String> matchedAbilities;

    private double matchedAbilitiesPercentage;

    public void calculateUserProperties(User user) {
        this.setUserAppliedIfApplied(user.getJobsApplied());
        this.calculateMatchedAbilities(user.getAllAbilities());
    }

    public void calculateMatchedAbilities(Set<String> userAbilities) {
        this.matchedAbilities = this.abilities.stream().filter(userAbilities::contains).collect(Collectors.toSet());
        this.matchedAbilitiesPercentage = (double) this.matchedAbilities.size() / this.abilities.size();
    }

    private void setUserAppliedIfApplied(List<JobPost> jobsApplied){
        if(jobsApplied.stream().anyMatch(x -> x.getId().equals(this.id))) {
            this.userApplied = true;
        }
    }
}
