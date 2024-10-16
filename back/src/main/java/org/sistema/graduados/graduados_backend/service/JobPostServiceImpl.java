package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.sistema.graduados.graduados_backend.service.interfaces.MailFactory;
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
    private final EmailService emailService;
    private final MailFactory mailFactory;
    private final ModelMapper mapper;

    public JobPostServiceImpl(JobPostRepository jobPostRepository,
                              UserRepository userRepository,
                              UserService userService,
                              EmailService emailService,
                              MailFactory mailFactory) {
        this.jobPostRepository = jobPostRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.emailService = emailService;
        this.mailFactory = mailFactory;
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

        var userJobPosts = mapToUserJobPosts(jobPosts);

        currentUser.calculateAllAbilities();

        userJobPosts.forEach(userJobPost -> userJobPost.calculateUserProperties(currentUser));

        return userJobPosts.stream().filter(x-> x.isActive() & !x.isUserApplied()).toList();
    }

    @Override
    public List<UserJobPost> getMyJobPosts() {
        var currentUser = userService.getCurrentUser();

        var userJobPosts = mapToUserJobPosts(currentUser.getJobsApplied());

        userJobPosts.forEach(userJobPost -> userJobPost.calculateMatchedAbilities(currentUser.getAllAbilities()));

        userJobPosts.forEach(userJobPost -> userJobPost.setUserApplied(true));

        return userJobPosts;
    }

    @Override
    public List<UserJobPost> getRecommendedPosts() {
        var currentUser = userService.getCurrentUser();

        var jobPosts = jobPostRepository.findAll();

        var userJobPosts = mapToUserJobPosts(jobPosts);

        currentUser.calculateAllAbilities();

        userJobPosts.forEach(userJobPost -> userJobPost.calculateUserProperties(currentUser));

        userJobPosts
                .sort((a, b) -> Double.compare(b.getMatchedAbilitiesPercentage(), a.getMatchedAbilitiesPercentage()));

        return userJobPosts.stream().filter(x -> x.getMatchedAbilitiesPercentage() > 0 & x.isActive() & !x.isUserApplied()).toList();
    }

    @Override
    public UserJobPost getJobPost(String id) {
        var jobPost = findJobPostById(id);
        var mappedJobPost = mapper.map(jobPost, UserJobPost.class);
        var currentUser = userService.getCurrentUser();
        currentUser.calculateAllAbilities();
        mappedJobPost.calculateUserProperties(currentUser);
        return mappedJobPost;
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

        if(!user.containsJobApplied(jobPost)) {
            user.addJobsApplied(jobPost);

            var jobPostApplicationEmail = mailFactory.createJobPostApplicationEmail(jobPost, jobApplication, user);

            emailService.sendJobPostAppliedEmail(jobPostApplicationEmail);

            userService.updateUser(user);
        }
    }

    @Override
    public void cancelApplication(String jobPostId) {
        var user = userService.getCurrentUser();

        var jobTitle = getJobPost(jobPostId).getTitle();

        user.removeJobApplied(jobPostId);

        emailService.sendJobPostApplicationCanceledEmail(user.getEmail(), user.getFullName(), jobTitle);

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

    @Override
    public void deleteJobPost(String id) {
        var jobPost = findJobPostById(id);

        var jobAppliedUsers = userRepository.findAllByJobsAppliedContaining(jobPost);

        jobAppliedUsers.forEach(user -> {
            user.removeJobApplied(id);
            userRepository.save(user);
        });

        jobPostRepository.deleteById(id);
    }

    private List<UserJobPost> mapToUserJobPosts(List<JobPost> jobPosts) {
        return jobPosts.stream()
                .map(jobPost -> mapper.map(jobPost, UserJobPost.class))
                .collect(Collectors.toList());
    }

    private JobPost findJobPostById(String id) {
        return jobPostRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Job post not found"));
    }
}
