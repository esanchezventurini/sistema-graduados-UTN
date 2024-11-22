package org.sistema.graduados.graduados_backend.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.modelmapper.ModelMapper;
import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.dto.user.BasicUserDTO;
import org.sistema.graduados.graduados_backend.model.Abilities.JobTitle;
import org.sistema.graduados.graduados_backend.model.Abilities.Responsibility;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobPostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.JobTitleRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.sistema.graduados.graduados_backend.service.interfaces.MailFactory;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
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
    private final JobTitleRepository jobTitleRepository;


    public JobPostServiceImpl(JobPostRepository jobPostRepository,
                              UserRepository userRepository,
                              UserService userService,
                              EmailService emailService,
                              MailFactory mailFactory, JobTitleRepository jobTitleRepository) {
        this.jobPostRepository = jobPostRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.emailService = emailService;
        this.mailFactory = mailFactory;
        this.jobTitleRepository = jobTitleRepository;
        this.mapper = new ModelMapper();
    }

    @Override
    public void readAndSaveJobTitleFromExcel() throws IOException {
        InputStream excelFile = getClass().getResourceAsStream("/aptitudes.xlsx");
        assert excelFile != null;
        Workbook workbook = new XSSFWorkbook(excelFile);
        Sheet sheet = workbook.getSheetAt(1); // Read the second sheet

        List<JobTitle> jobTitles = new ArrayList<>();
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // Skip header row
            if(row.getCell(0)==null || row.getCell(0).getStringCellValue().isEmpty()){
                break;
            }

            JobTitle jobTitle = new JobTitle();
            jobTitle.setSector(row.getCell(0).getStringCellValue());
            jobTitle.setPosition(row.getCell(1).getStringCellValue());
            jobTitle.setResponsibilityLevel(Responsibility.valueOf(getCellValue(row.getCell(2))));

            jobTitles.add(jobTitle);
        }

        workbook.close();
        jobTitleRepository.saveAll(jobTitles);
    }

    private String getCellValue(Cell cell) {
        return cell == null ? "" : cell.getStringCellValue();
    }

    @Override
    public void deleteAllJobTitles() {
        jobTitleRepository.deleteAll();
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

        var userJobPosts = mapToUserJobPosts(jobPosts, currentUser.getAdmin());

        currentUser.calculateAllAbilities();

        userJobPosts.forEach(userJobPost -> userJobPost.calculateUserProperties(currentUser));

        return userJobPosts.stream().filter(x-> x.isActive() & !x.isUserApplied()).toList();
    }

    @Override
    public List<UserJobPost> getMyJobPosts() {
        var currentUser = userService.getCurrentUser();

        var userJobPosts = mapToUserJobPosts(currentUser.getJobsApplied(), false);

        userJobPosts.forEach(userJobPost -> userJobPost.calculateMatchedAbilities(currentUser.getAllAbilities()));

        userJobPosts.forEach(userJobPost -> userJobPost.setUserApplied(true));

        return userJobPosts;
    }

    @Override
    public List<UserJobPost> getRecommendedPosts() {
        var currentUser = userService.getCurrentUser();

        var jobPosts = jobPostRepository.findAll();

        var userJobPosts = mapToUserJobPosts(jobPosts, false);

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

            var basicUserDTO = mapper.map(user, BasicUserDTO.class);
            basicUserDTO.setId(user.getId().toString());

            jobPost.addApplicant(basicUserDTO);

            var jobPostApplicationEmail = mailFactory.createJobPostApplicationEmail(jobPost, jobApplication, user);

            emailService.sendJobPostAppliedEmail(jobPostApplicationEmail);

            userService.updateUser(user);

            jobPostRepository.save(jobPost);
        }
    }

    @Override
    public void cancelApplication(String jobPostId) {
        var user = userService.getCurrentUser();

        var jobPost = findJobPostById(jobPostId);

        user.removeJobApplied(jobPostId);

        emailService.sendJobPostApplicationCanceledEmail(jobPost.getContact(), user.getFullName(), jobPost.getTitle());

        userService.updateUser(user);

        jobPost.removeApplicantById(user.getId().toString());

        jobPostRepository.save(jobPost);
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

    private List<UserJobPost> mapToUserJobPosts(List<JobPost> jobPosts, boolean isAdmin) {
        return jobPosts.stream()
                .map(jobPost -> mapToUserJobPost(jobPost, isAdmin))
                .collect(Collectors.toList());
    }

    private UserJobPost mapToUserJobPost(JobPost jobPost, boolean isAdmin) {
        var userJobPost =  mapper.map(jobPost, UserJobPost.class);

        if(isAdmin)
            userJobPost.setApplicants(jobPost.getApplicants()
                    .stream()
                    .map(user -> mapper.map(user, BasicUserDTO.class))
                    .toList());

        return userJobPost;
    }

    private JobPost findJobPostById(String id) {
        return jobPostRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Job post not found"));
    }
}
