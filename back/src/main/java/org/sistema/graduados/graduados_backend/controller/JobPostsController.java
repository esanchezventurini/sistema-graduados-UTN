package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.UserJobPost;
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
@CrossOrigin(origins = "http://localhost:3000")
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

    @GetMapping()
    ResponseEntity<List<UserJobPost>> getJobPosts() {
        return ResponseEntity.ok(jobPostService.getJobPosts());
    }

    @GetMapping("/me")
    ResponseEntity<List<JobPost>> getMyJobPosts() {
        return ResponseEntity.ok(jobPostService.getMyJobPosts());
    }

    @GetMapping("/{id}")
    ResponseEntity<JobPost> getJobPost(@PathVariable String id) {
        return ResponseEntity.ok(jobPostService.getJobPost(id));
    }

    @PostMapping("/{id}/candidates")
    void addCandidateToJobPost(@PathVariable String id,
                               @RequestParam("pretendedSalary") int pretendedSalary,
                               @RequestParam("resume") MultipartFile resume) {
        var jobApplication = new JobApplication(pretendedSalary, resume);

        jobPostService.applyToJob(id, jobApplication);
    }

    @DeleteMapping("/{id}/candidates/me")
    void removeCandidateFromJobPost(@PathVariable String id) {
        jobPostService.cancelApplication(id);
    }

    @PutMapping("/{id}")
    ResponseEntity<JobPost> updateJobPostsState(@PathVariable String id, @RequestBody JobPost jobPost) {
        return ResponseEntity.ok(jobPostService.updateJobPost(id, jobPost));
    }

    @DeleteMapping("/{id}")
    void deleteJobPost(@PathVariable String id) {
        jobPostService.deleteJobPost(id);
    }
}
