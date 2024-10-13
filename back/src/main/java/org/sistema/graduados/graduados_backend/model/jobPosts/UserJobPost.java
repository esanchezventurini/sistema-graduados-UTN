package org.sistema.graduados.graduados_backend.model.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
public class UserJobPost {
    @Id
    @Setter
    private String id;

    @Setter
    private String title;

    @Setter
    private String description;

    @Setter
    private String companyLogo;

    @Setter
    private String company;

    @Setter
    private String location;

    @Setter
    private Modality modality;

    @Setter
    private Salary salary;

    @Setter
    private LocalDate finishDate;

    @Setter
    private Set<String> abilities;

    @Setter
    private boolean active = true;

    @Setter
    @Email
    private String contact;

    @Setter
    private boolean userApplied = false;

    @Setter
    private Set<String> matchedAbilities;

    @Setter
    private double matchedAbilitiesPercentage;

    public void calculateUserProperties(User user) {
        this.setUserAppliedIfApplied(user.getJobsApplied());
        this.calculateMatchedAbilities(user.getAllAbilities());
    }

    public void calculateMatchedAbilities(Set<String> userAbilities) {
        this.matchedAbilities = this.abilities.stream().filter(x -> userAbilities.contains(x)).collect(Collectors.toSet());
        this.matchedAbilitiesPercentage = (double) this.matchedAbilities.size() / this.abilities.size();
    }

    private void setUserAppliedIfApplied(List<JobPost> jobsApplied){
        if(jobsApplied.stream().anyMatch(x -> x.getId().equals(this.id))) {
            this.userApplied = true;
        }
    }
}
