package org.sistema.graduados.graduados_backend.model.jobPosts;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

public class JobApplication {
    @Getter
    private int pretendedSalary;

    @Getter
    private MultipartFile resume;

    public JobApplication(int pretendedSalary, MultipartFile resume) {
        this.pretendedSalary = pretendedSalary;
        this.resume = resume;
    }
}
