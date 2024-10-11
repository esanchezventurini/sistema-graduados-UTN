package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
public class JobApplication {
    private Integer pretendedSalary;

    private MultipartFile resume;

    private MultipartFile systemCreatedResume;

    public JobApplication(Integer pretendedSalary, MultipartFile resume, MultipartFile systemCreatedResume) {
        this.pretendedSalary = pretendedSalary;
        this.resume = resume;
        this.systemCreatedResume = systemCreatedResume;
    }
}
