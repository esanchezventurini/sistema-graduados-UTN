package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.*;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/jobPosts"
)
public class JobPostsController {
    private final JobPostService jobPostService;

    @Autowired
    public JobPostsController(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    @PostMapping()
    ResponseEntity<JobPost> createJobPost(@RequestBody JobPostDTO jobPostDTO) {
        var createdJobPost = jobPostService.createJobPost(jobPostDTO);

        return ResponseEntity.ok(createdJobPost);
    }

    @PostMapping("/{id}/expiration")
    void finishJobPost(@PathVariable String id) {
        jobPostService.finishJobPost(id);
    }

    @PutMapping("/{id}")
    ResponseEntity<JobPost> updateJobPostsState(@PathVariable String id, @RequestBody JobPost jobPost) {
        return ResponseEntity.ok(jobPostService.updateJobPost(id, jobPost));
    }

    @DeleteMapping("/{id}")
    void deleteJobPost(@PathVariable String id) {
        jobPostService.deleteJobPost(id);
    }

    @GetMapping()
    ResponseEntity<List<UserJobPost>> getJobPosts() {
        return ResponseEntity.ok(jobPostService.getJobPosts());
    }

    @GetMapping("/me")
    ResponseEntity<List<UserJobPost>> getMyJobPosts() {
        return ResponseEntity.ok(jobPostService.getMyJobPosts());
    }

    @GetMapping("/recommended")
    ResponseEntity<List<UserJobPost>> getRecommendedPosts() {
        return ResponseEntity.ok(jobPostService.getRecommendedPosts());
    }

    @GetMapping("/{id}")
    ResponseEntity<UserJobPost> getJobPost(@PathVariable String id) {
        return ResponseEntity.ok(jobPostService.getJobPost(id));
    }

    @PostMapping("/{id}/candidates")
    void addCandidateToJobPost(@PathVariable String id,
                               @RequestParam(value = "salaryAmount", required = false) double salaryAmount,
                               @RequestParam(value = "salaryCurrency") String salaryCurrency,
                               @RequestParam(value = "salaryPeriod") String salaryPeriod,
                               @RequestParam(value = "salaryFrequency") String salaryFrequency,
                               @RequestParam(value = "cv", required = false) MultipartFile resume,
                               @RequestParam(value = "profile", required = false) MultipartFile systemCreatedResume) {
        if(resume == null && systemCreatedResume == null) {
            throw new IllegalArgumentException("CV is required.");
        }

        var pretendedSalary = salaryAmount > 0 ? new Salary(Currency.valueOf(salaryCurrency),
                salaryAmount,
                JobPeriod.valueOf(salaryPeriod),
                SalaryFrequency.valueOf(salaryFrequency)) : null;
        var jobApplication = new JobApplication(pretendedSalary, resume, systemCreatedResume);

        jobPostService.applyToJob(id, jobApplication);
    }

    @DeleteMapping("/{id}/candidates/me")
    void removeCandidateFromJobPost(@PathVariable String id) {
        jobPostService.cancelApplication(id);
    }
}
