package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
public class JobPostApplicationEmail {
    private String to;
    private MultipartFile resume;
    private MultipartFile systemCreatedResume;
    private String jobPostTitle;
    private String applicantFullName;
    private Integer pretendedSalary;

    public JobPostApplicationEmail(String to,
                                   MultipartFile resume,
                                   MultipartFile systemCreatedResume,
                                   String jobPostTitle,
                                   String applicantFullName,
                                   Integer pretendedSalary) {
        this.to = to;
        this.resume = resume;
        this.systemCreatedResume = systemCreatedResume;
        this.jobPostTitle = jobPostTitle;
        this.applicantFullName = applicantFullName;
        this.pretendedSalary = pretendedSalary;
    }
}
