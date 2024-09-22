package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class JobPostServiceImpl implements JobPostService {
    private final JobPostRepository jobPostRepository;
    private final UserRepository userRepository;
    private final UserService userService;
    private final ModelMapper mapper;

    public JobPostServiceImpl(JobPostRepository jobPostRepository, UserRepository userRepository, UserService userService) {
        this.jobPostRepository = jobPostRepository;
        this.userRepository = userRepository;
        this.userService = userService;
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
    public List<UserJobPost> getJobPosts() {
        var currentUser = userService.getCurrentUser();

        var jobPosts = jobPostRepository.findAll();

        var userJobPosts = jobPosts.stream()
                .map(jobPost -> mapper.map(jobPost, UserJobPost.class))
                .collect(Collectors.toList());

        userJobPosts.forEach(userJobPost -> userJobPost.setUserAppliedIfApplied(currentUser));

        return userJobPosts;
    }

    @Override
    public List<JobPost> getMyJobPosts() {
        var currentUser = userService.getCurrentUser();

        return currentUser.getJobsApplied();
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

    @Override
    public void applyToJob(String jobPostId, JobApplication jobApplication) {
        var jobPost = findJobPostById(jobPostId);

        var user = userService.getCurrentUser();

        user.addJobsApplied(jobPost);

        userService.updateUser(user);
    }

    @Override
    public void cancelApplication(String jobPostId) {
        var user = userService.getCurrentUser();

        user.removeJobApplied(jobPostId);

        userService.updateUser(user);
    }

    @Override
    public JobPost updateJobPost(String id, JobPost jobPost) {
        var jobPostFromDb = findJobPostById(id);

        var jobAppliedUsers = userRepository.findAllByJobsAppliedContaining(jobPostFromDb);

        jobAppliedUsers.forEach(user -> {
            user.removeJobApplied(id);
            user.addJobsApplied(jobPost);
            userRepository.save(user);
        });

        jobPost.setId(id);
        return jobPostRepository.save(jobPost);
    }

    private JobPost findJobPostById(String id) {
        return jobPostRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Job post not found"));
    }
}
