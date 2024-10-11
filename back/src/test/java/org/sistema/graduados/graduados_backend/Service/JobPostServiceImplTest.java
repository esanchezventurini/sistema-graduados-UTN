package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.JobPostServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class JobPostServiceImplTest {

    @Mock
    private JobPostRepository jobPostRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserService userService;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private JobPostServiceImpl jobPostService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        jobPostService = new JobPostServiceImpl(jobPostRepository, userRepository, userService, emailService);
    }

    @Test
    public void testCreateJobPost() {
        JobPostDTO jobPostDTO = new JobPostDTO();
        JobPost jobPost = new JobPost();
        when(jobPostRepository.save(any(JobPost.class))).thenReturn(jobPost);

        JobPost result = jobPostService.createJobPost(jobPostDTO);

        assertNotNull(result);
        verify(jobPostRepository, times(1)).save(any(JobPost.class));
    }

    @Test
    public void testFinishJobPost() {
        JobPost jobPost = new JobPost();
        jobPost.setActive(true);
        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));

        jobPostService.finishJobPost("jobPostId");

        assertFalse(jobPost.isActive());
        verify(jobPostRepository, times(1)).save(jobPost);
    }

    @Test
    public void testGetJobPosts() {
        User user= new User();
        user.setAbilities(Set.of(("ability")));
        when(userService.getCurrentUser()).thenReturn(user);
        JobPost jobPost = new JobPost();
        jobPost.setAbilities(Set.of("ability"));
        when(jobPostRepository.findAll()).thenReturn(List.of(jobPost));

        List<UserJobPost> result = jobPostService.getJobPosts();

        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

    @Test
    public void testGetMyJobPosts() {
        User currentUser = new User();
        when(userService.getCurrentUser()).thenReturn(currentUser);

        List<UserJobPost> result = jobPostService.getMyJobPosts();

        assertNotNull(result);
    }

    @Test
    public void testGetJobPost() {
        JobPost jobPost = new JobPost();
        jobPost.setAbilities(Set.of("ability"));
        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));
        User user= new User();
        user.setAbilities(Set.of(("ability")));
        when(userService.getCurrentUser()).thenReturn(user);

        UserJobPost result = jobPostService.getJobPost("jobPostId");

        assertNotNull(result);
    }

    @Test
    public void testUpdateJobPostsState() {
        JobPost jobPost = new JobPost();
        jobPost.setActive(true);
        when(jobPostRepository.findByActiveAndFinishDateIsBefore(anyBoolean(), any(Date.class))).thenReturn(List.of(jobPost));

        jobPostService.updateJobPostsState();

        assertFalse(jobPost.isActive());
        verify(jobPostRepository, times(1)).save(jobPost);
    }

    @Test
    public void testApplyToJob() {
        JobPost jobPost = new JobPost();
        jobPost.setTitle("Job Title");
        jobPost.setContact("contact@example.com");

        User user = new User();
        user.setEmail("test@example.com");
        user.setFirstName("Test");
        user.setLastName("User");

        JobApplication jobApplication = new JobApplication(2100, null);

        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));
        when(userService.getCurrentUser()).thenReturn(user);

        Mockito.doNothing().when(emailService).sendJobPostAppliedEmail(
                eq("contact@example.com"),
                any(),
                eq("Test User"),
                eq("Job Title")
        );
        Mockito.doNothing().when(userService).updateUser(user);

        jobPostService.applyToJob("jobPostId", jobApplication);

        verify(emailService, times(1)).sendJobPostAppliedEmail(
                eq("contact@example.com"),
                any(),
                eq("Test User"),
                eq("Job Title")
        );
        verify(userService, times(1)).updateUser(user);
    }
    @Test
    public void testCancelApplication() {
        User user= new User();
        user.setAbilities(Set.of(("ability")));
        user.setEmail("test@example.com");
        user.setFirstName("Test");
        user.setLastName("User");
        when(userService.getCurrentUser()).thenReturn(user);
        JobPost jobPost = new JobPost();
        jobPost.setAbilities(Set.of("ability"));
        jobPost.setTitle("Job Title");

        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));

        jobPostService.cancelApplication("jobPostId");
        verify(emailService, times(1)).sendJobPostApplicationCanceledEmail(
                eq("test@example.com"),
                eq("Test User"),
                eq("Job Title")
        );
        verify(userService, times(1)).updateUser(user);
    }

    @Test
    public void testUpdateJobPost() {
        JobPost jobPost = new JobPost();
        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));
        when(jobPostRepository.save(any(JobPost.class))).thenReturn(jobPost);

        JobPost result = jobPostService.updateJobPost("jobPostId", jobPost);

        assertNotNull(result);
        verify(jobPostRepository, times(1)).save(jobPost);
    }

    @Test
    public void testDeleteJobPost() {
        JobPost jobPost = new JobPost();
        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));

        jobPostService.deleteJobPost("jobPostId");

        verify(jobPostRepository, times(1)).deleteById("jobPostId");
    }
}