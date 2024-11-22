package org.sistema.graduados.graduados_backend.Service;

import org.bson.types.ObjectId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.Abilities.Ability;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.jobPosts.*;
import org.sistema.graduados.graduados_backend.model.jobPosts.Currency;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.JobPostServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.MailFactory;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;

import java.util.*;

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

    @Mock
    private MailFactory mailFactory;

    @InjectMocks
    private JobPostServiceImpl jobPostService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        jobPostService = new JobPostServiceImpl(jobPostRepository, userRepository, userService, emailService, mailFactory,null);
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
        user.setAbilities(Set.of((new Ability("ability"))));
        user.setEducationalHistories(new ArrayList<>());
        user.setWorkHistories(new ArrayList<>());
        user.setId(new ObjectId());
        user.setAdmin(true);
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
        user.setAbilities(Set.of((new Ability("ability"))));
        user.setEducationalHistories(new ArrayList<>());
        user.setWorkHistories(new ArrayList<>());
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
        user.setId(new ObjectId());

        JobApplication jobApplication = new JobApplication(new Salary(Currency.ARS, 1000, JobPeriod.FULL_TIME, SalaryFrequency.HOURLY),
                new MockMultipartFile("file", new byte[0]),
                new MockMultipartFile("file", new byte[0]));

        when(jobPostRepository.findById(anyString())).thenReturn(Optional.of(jobPost));
        when(userService.getCurrentUser()).thenReturn(user);

        var jobPostApplicationEmail = new JobPostApplicationEmail("contact@example.com",
                new MockMultipartFile("file", new byte[0]),
                new MockMultipartFile("file", new byte[0]),
                "Job Title",
                "Test User",
                new Salary(Currency.ARS, 1000, JobPeriod.FULL_TIME, SalaryFrequency.HOURLY));

        when(mailFactory.createJobPostApplicationEmail(jobPost, jobApplication, user)).thenReturn(jobPostApplicationEmail);
        Mockito.doNothing().when(emailService).sendJobPostAppliedEmail(jobPostApplicationEmail);
        Mockito.doNothing().when(userService).updateUser(user);

        jobPostService.applyToJob("jobPostId", jobApplication);

        verify(emailService, times(1)).sendJobPostAppliedEmail(jobPostApplicationEmail);
        verify(userService, times(1)).updateUser(user);
    }
    @Test
    public void testCancelApplication() {
        User user= new User();
        user.setAbilities(Set.of((new Ability("ability"))));
        user.setId(new ObjectId());
        user.setEmail("test@example.com");
        user.setFirstName("Test");
        user.setLastName("User");
        user.setEducationalHistories(new ArrayList<>());
        user.setWorkHistories(new ArrayList<>());
        when(userService.getCurrentUser()).thenReturn(user);
        JobPost jobPost = new JobPost();
        jobPost.setAbilities(Set.of("ability"));
        jobPost.setTitle("Job Title");
        jobPost.setContact("test@example.com");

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