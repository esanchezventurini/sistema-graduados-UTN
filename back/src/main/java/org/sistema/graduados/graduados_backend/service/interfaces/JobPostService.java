package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;

import java.io.IOException;
import java.util.List;

public interface JobPostService {
    void readAndSaveJobTitleFromExcel() throws IOException;
    void deleteAllJobTitles();
    JobPost createJobPost(JobPostDTO jobPost);
    void finishJobPost(String id);
    List<UserJobPost> getJobPosts();
    List<UserJobPost> getMyJobPosts();
    List<UserJobPost> getRecommendedPosts();
    UserJobPost getJobPost(String id);
    void updateJobPostsState();
    void applyToJob(String jobPostId, JobApplication jobApplicationDTO);
    void cancelApplication(String jobPostId);
    JobPost updateJobPost(String id, JobPost jobPost);
    void deleteJobPost(String id);
}
