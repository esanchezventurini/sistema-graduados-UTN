package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
public class JobApplication {
    private final Salary pretendedSalary;

    private final MultipartFile resume;

    private final MultipartFile systemCreatedResume;

    public JobApplication(Salary pretendedSalary, MultipartFile resume, MultipartFile systemCreatedResume) {
        this.pretendedSalary = pretendedSalary;
        this.resume = resume;
        this.systemCreatedResume = systemCreatedResume;
    }
}
