package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;

public interface JobPostService {
    JobPost createJobPost(JobPostDTO jobPost);
}
