package org.sistema.graduados.graduados_backend.configuration;

import org.sistema.graduados.graduados_backend.service.interfaces.JobPostService;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
@EnableAutoConfiguration
public class SchedulerConfig {
    private final JobPostService jobPostService;

    public SchedulerConfig(JobPostService jobPostService) {
        this.jobPostService = jobPostService;
    }

    @Scheduled(cron = "0 0 0 * * ?")
    public void updateJobPostsState() {
        jobPostService.updateJobPostsState();
    }
}