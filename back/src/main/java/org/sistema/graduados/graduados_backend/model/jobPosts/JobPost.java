package org.sistema.graduados.graduados_backend.model.jobPosts;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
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
    private boolean isRemote;
    @Getter
    private Salary salary;
    @Getter
    private Date finishDate;
    @Getter
    private Set<String> abilities;

    @Getter
    @Email
    private String contact;

    public JobPost(String title, String description, String companyLogo, String company, String location, boolean isRemote, Salary salary, Date finishDate, Set<String> abilities, String contact) {
        this.title = title;
        this.description = description;
        this.companyLogo = companyLogo;
        this.company = company;
        this.location = location;
        this.isRemote = isRemote;
        this.salary = salary;
        this.finishDate = finishDate;
        this.abilities = abilities;
        this.contact = contact;
    }
}
