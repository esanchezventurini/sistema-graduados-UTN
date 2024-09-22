package org.sistema.graduados.graduados_backend.model.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;

import java.util.Date;
import java.util.Set;

public class UserJobPost {
    @Id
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
    private boolean remote;

    @Getter
    @Setter
    private Salary salary;

    @Getter
    @Setter
    private Date finishDate;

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
    private boolean userApplied;

    public void setUserAppliedIfApplied(User user){
        if(user.getJobsApplied().stream().anyMatch(x -> x.getId().equals(this.id))){
            this.userApplied = true;
        }
    }
}
