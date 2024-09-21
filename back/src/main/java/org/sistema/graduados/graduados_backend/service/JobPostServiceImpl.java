package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class JobPostServiceImpl implements JobPostService {
    private final JobPostRepository jobPostRepository;
    private final ModelMapper mapper;

    public JobPostServiceImpl(JobPostRepository jobPostRepository) {
        this.jobPostRepository = jobPostRepository;
        this.mapper = new ModelMapper();
    }

    @Override
    public JobPost createJobPost(JobPostDTO jobPost) {
        var post = mapper.map(jobPost, JobPost.class);
        return jobPostRepository.save(post);
    }

    @Override
    public void finishJobPost(String id) {
        var jobPost = findJobPostById(id);
        jobPost.setActive(false);
        jobPostRepository.save(jobPost);
    }

    @Override
    public List<JobPost> getJobPosts() {
        return jobPostRepository.findAll();
    }

    @Override
    public JobPost getJobPost(String id) {
        return findJobPostById(id);
    }

    @Override
    public void updateJobPostsState() {
        var jobPosts = jobPostRepository.findByActiveAndFinishDateIsBefore(true, new Date());
        jobPosts.forEach(jobPost -> {
            jobPost.setActive(false);
            jobPostRepository.save(jobPost);
        });
    }

    private JobPost findJobPostById(String id) {
        return jobPostRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Job post not found"));
    }
}
