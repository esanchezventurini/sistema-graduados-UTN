package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;

import java.util.List;

public interface JobPostService {
    JobPost createJobPost(JobPostDTO jobPost);
    void finishJobPost(String id);
    List<JobPost> getJobPosts();
    JobPost getJobPost(String id);
    void updateJobPostsState();
}
