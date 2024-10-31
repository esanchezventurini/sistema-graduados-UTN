package org.sistema.graduados.graduados_backend.model.Users;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Country;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.statistics.UserCompany;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Getter
@Setter
@NoArgsConstructor
@Document(collection = "users")
public class User implements UserDetails {
    @Id
    private ObjectId id;

    private String firstName;

    private String lastName;

    private String picture;
    @Email
    private String email;

    private String password;

    private DocumentType documentType;

    private String documentValue;

    private Boolean admin;

    private String userLinkedInId;

    private String urlUserLinkedIn;

    private LocalDate dateOfBirth;

    private String phone;

    private Country nationality;

    private Boolean livesAbroad;

    private List<EducationalHistory> educationalHistories;

    private List<WorkHistory> workHistories;

    private boolean validatedMail;

    private boolean validatedDocumentIdentifier;

    private boolean pendingApprove;

    private Set<Ability> abilities = Collections.emptySet();

    private List<JobPost> jobsApplied = new ArrayList<>();

    private Set<String> allAbilities = Collections.emptySet();

    public User(String firstName, String lastName, String email, String password, boolean admin) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.admin = admin;
    }

    public User(String firstName, String lastName, String picture, String email,DocumentType documentType,
                String documentValue,String userLinkedInId,LocalDate dateOfBirth, String phone,
                Country nationality, Boolean livesAbroad,List<EducationalHistory> educationalHistories,
                List<WorkHistory> workHistories, Boolean pendingApprove, String urlUserLinkedIn, Set<Ability> abilities) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.picture = picture;
        this.email = email;
        this.documentType = documentType;
        this.documentValue = documentValue;
        this.userLinkedInId = userLinkedInId;
        this.dateOfBirth = dateOfBirth;
        this.phone = phone;
        this.nationality = nationality;
        this.livesAbroad = livesAbroad;
        this.educationalHistories = educationalHistories;
        this.workHistories = workHistories;
        this.admin= false;
        this.validatedMail = false;
        this.validatedDocumentIdentifier = false;
        this.pendingApprove = pendingApprove;
        this.urlUserLinkedIn = urlUserLinkedIn;
        this.abilities = abilities;
    }

    public User(String firstName, String lastName, String picture, String email, String userLinkedInId,String urlUserLinkedIn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.picture = picture;
        this.email = email;
        this.documentType = DocumentType.Otro;
        this.documentValue = "";
        this.userLinkedInId = userLinkedInId;
        this.educationalHistories = new ArrayList<>();
        this.workHistories = new ArrayList<>();
        this.admin= false;
        this.validatedMail = false;
        this.urlUserLinkedIn=urlUserLinkedIn;
    }

    public Boolean isRegisterComplete() {
        var firstNameOk = firstName != null && !firstName.trim().isEmpty();
        var lastNameOk = lastName != null && !lastName.trim().isEmpty();
        var emailOk = email != null && !email.trim().isEmpty();
        var dniOk = documentType != null && documentValue != null && !documentValue.trim().isEmpty();
        var phoneOk = phone != null && !phone.trim().isEmpty();

        return firstNameOk && lastNameOk && emailOk && dniOk && phoneOk && dateOfBirth != null && nationality != null
             && livesAbroad != null && !workHistories.isEmpty() && !educationalHistories.isEmpty();
    }

    public void calculateAllAbilities() {
        var allAbilities = new java.util.HashSet<>(Set.copyOf(abilities));

        for (var educationalHistory : educationalHistories) {
            allAbilities.addAll(educationalHistory.getAbilities());
        }

        for (var workHistory : workHistories) {
            allAbilities.addAll(workHistory.getAbilities());
        }

        this.allAbilities = allAbilities.stream().map(Ability::getAbility).collect(Collectors.toSet());
    }

    public List<WorkHistory> getWorkHistoriesFilteredByYear(String startYear, String endYear) {
        var filteredWorkHistories = workHistories;

        filteredWorkHistories.sort(Comparator.comparing(WorkHistory::getStartDate));

        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            filteredWorkHistories = filterByStartedDate(filteredWorkHistories, startDate);
        }

        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            filteredWorkHistories = filterByEndDate(filteredWorkHistories, endDate);
        }

        return filteredWorkHistories;
    }

    public Set<String> getWorkAbilities(String startYear, String endYear) {
        var workAbilities = new java.util.HashSet<Ability>();

        var filteredWorkHistories = getWorkHistoriesFilteredByYear(startYear, endYear);

        for (var workHistory : filteredWorkHistories) {
            workAbilities.addAll(workHistory.getAbilities());
        }

        return workAbilities.stream().map(Ability::getAbility).collect(Collectors.toSet());
    }

    public List<UserCompany> getUserCompaniesFilteredByYear(String startYear, String endYear) {
        var userCompanies = getUserCompanies();

        if(startYear !=null){
            LocalDate startDate = LocalDate.of(Integer.parseInt(startYear), 1, 1);
            userCompanies = userCompanies.stream().filter(userCompany -> userCompany.getEndDate().isAfter(startDate)).toList();
        }

        if(endYear !=null){
            LocalDate endDate = LocalDate.of(Integer.parseInt(endYear), 12, 31);
            userCompanies = userCompanies.stream().filter(userCompany -> userCompany.getStartDate().isBefore(endDate)).toList();
        }

        return userCompanies;
    }

    private List<UserCompany> getUserCompanies() {
        var userCompanies = new ArrayList<UserCompany>();

        for (var workHistory : workHistories) {
            if(workHistory.getCurrentJob()){
                workHistory.setEndDate(LocalDate.now());
            }
        }

        var workHistoriesGroupedByEmployer = workHistories.stream().collect(Collectors.groupingBy(WorkHistory::getEmployerName));

        for (var entry : workHistoriesGroupedByEmployer.entrySet()) {
            var workHistories = entry.getValue();
            var startDate = workHistories.stream().map(WorkHistory::getStartDate).min(LocalDate::compareTo).get();
            var endDate = workHistories.stream().map(WorkHistory::getEndDate).max(LocalDate::compareTo).get();
            var timeInCompany = (int) workHistories.stream().mapToLong(workHistory -> workHistory.getEndDate().toEpochDay() - workHistory.getStartDate().toEpochDay()).sum();

            userCompanies.add(new UserCompany(entry.getKey(), timeInCompany, startDate, endDate));
        }

        return userCompanies;
    }

    public @Email String getEmail() {
        return email;
    }

    public void setEmail(@Email String email) {
        this.email = email;
    }

    public void setPendingApprove(Boolean pendingApprove) {
        this.pendingApprove = pendingApprove;
    }

    public Boolean getPendingApprove() {
        return pendingApprove;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (admin) {
            return Collections.singleton(new SimpleGrantedAuthority("ADMIN"));
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public void addJobsApplied(JobPost jobPost) {
        this.jobsApplied.add(jobPost);
    }

    public void removeJobApplied(String jobPostId) {
        this.jobsApplied.removeIf(jobPost -> jobPost.getId().equals(jobPostId));
    }

    public boolean containsJobApplied(JobPost jobPost) {
        return this.jobsApplied.stream().anyMatch(jobApplied -> jobApplied.getId().equals(jobPost.getId()));
    }

    public boolean isFreelancer() {
        var currentJob = getCurrentJob();
        return currentJob != null && currentJob.getEmployerName().equals("Freelancer");
    }

    public boolean isEntrepreneur() {
        var currentJob = getCurrentJob();
        return currentJob != null && currentJob.getEmployerName().equals("Emprendedor");
    }

    public WorkHistory getCurrentJob() {
        return workHistories.stream().filter(WorkHistory::getCurrentJob).findFirst().orElse(null);
    }

    private List<WorkHistory> filterByStartedDate(List<WorkHistory> workHistories, LocalDate startDate) {
        workHistories.forEach(workHistory -> {
            if(workHistory.getCurrentJob()){
                workHistory.setEndDate(LocalDate.now());
            }
        });
        return workHistories.stream().filter(workHistory -> workHistory.getEndDate().isAfter(startDate)).toList();
    }

    private List<WorkHistory> filterByEndDate(List<WorkHistory> workHistories, LocalDate endDate) {
        return workHistories.stream().filter(workHistory -> workHistory.getStartDate().isBefore(endDate)).toList();
    }
}
