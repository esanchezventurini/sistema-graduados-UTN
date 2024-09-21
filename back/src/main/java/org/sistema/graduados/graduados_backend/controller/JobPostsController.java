package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.jobPosts.JobPostDTO;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    ResponseEntity<JobPost> createCommunity(@RequestBody JobPostDTO jobPostDTO) {
        var createdJobPost = jobPostService.createJobPost(jobPostDTO);

        return ResponseEntity.ok(createdJobPost);
    }

    @PostMapping("/{id}/expiration")
    void finishJobPost(@PathVariable String id) {
        jobPostService.finishJobPost(id);
    }

    @GetMapping()
    ResponseEntity<List<JobPost>> getJobPosts() {
        return ResponseEntity.ok(jobPostService.getJobPosts());
    }

    @GetMapping("/{id}")
    ResponseEntity<JobPost> getJobPost(@PathVariable String id) {
        return ResponseEntity.ok(jobPostService.getJobPost(id));
    }
}
