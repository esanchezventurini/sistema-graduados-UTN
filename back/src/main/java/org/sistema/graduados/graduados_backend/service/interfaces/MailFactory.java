package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobApplication;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPost;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPostApplicationEmail;

public interface MailFactory {
    JobPostApplicationEmail createJobPostApplicationEmail(JobPost jobPost, JobApplication jobApplication, User user);
}
