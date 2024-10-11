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

public class UserJobPost {
    @Id
    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private String title;

    @Getter
    @Setter
    private String description;

    @Getter
    @Setter
    private String companyLogo;

    @Getter
    @Setter
    private String company;

    @Getter
    @Setter
    private String location;

    @Getter
    @Setter
    private Modality modality;

    @Getter
    @Setter
    private Salary salary;

    @Getter
    @Setter
    private LocalDate finishDate;

    @Getter
    @Setter
    private Set<String> abilities;

    @Getter
    @Setter
    private boolean active = true;

    @Getter
    @Setter
    @Email
    private String contact;

    @Getter
    @Setter
    private boolean userApplied = false;

    @Getter
    @Setter
    private Set<String> matchedAbilities;

    @Getter
    @Setter
    private double matchedAbilitiesPercentage;

    public void calculateUserProperties(User user) {
        this.setUserAppliedIfApplied(user.getJobsApplied());
        this.calculateMatchedAbilities(user.getAbilities());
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
