package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
public class JobPostApplicationEmail {
    private final String to;
    private final MultipartFile resume;
    private final MultipartFile systemCreatedResume;
    private final String jobPostTitle;
    private final String applicantFullName;
    private final Salary pretendedSalary;

    public JobPostApplicationEmail(String to,
                                   MultipartFile resume,
                                   MultipartFile systemCreatedResume,
                                   String jobPostTitle,
                                   String applicantFullName,
                                   Salary pretendedSalary) {
        this.to = to;
        this.resume = resume;
        this.systemCreatedResume = systemCreatedResume;
        this.jobPostTitle = jobPostTitle;
        this.applicantFullName = applicantFullName;
        this.pretendedSalary = pretendedSalary;
    }
}
