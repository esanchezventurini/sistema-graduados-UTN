package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.stereotype.Service;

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
}
