package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPostApplicationEmail;
import org.sistema.graduados.graduados_backend.service.interfaces.MailFactory;
import org.springframework.stereotype.Service;

@Service
public class MailFactoryImpl implements MailFactory {
    @Override
    public JobPostApplicationEmail createJobPostApplicationEmail(JobPost jobPost, JobApplication jobApplication, User user) {
        return new JobPostApplicationEmail(jobPost.getContact(),
                jobApplication.getResume(),
                jobApplication.getSystemCreatedResume(),
                jobPost.getTitle(),
                user.getFullName(),
                jobApplication.getPretendedSalary());
    }
}
