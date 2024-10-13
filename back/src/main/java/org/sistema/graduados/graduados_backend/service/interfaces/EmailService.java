package org.sistema.graduados.graduados_backend.service.interfaces;

import jakarta.mail.internet.MimePart;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPostApplicationEmail;
import org.springframework.web.multipart.MultipartFile;

public interface EmailService {
    void sendPasswordResetEmail(String to, String fullName, String token);
    void sendPostApprovedEmail(String to, String fullName, String postTitle, String postId);
    void sendPostRejectedEmail(String to, String fullName, String postTitle, String rejectionReason);
    void sendUserValidationEmail(String to, String fullName, String token);
    void sendUserValidationDocumentEmail(String to, String fullName,String id);
    void sendChangesOnEvent(String email, String fullName, EditPostDTO eventNew, Event eventPrev);
    void sendUserRejectedEmail(String to, String fullName, String rejectionReason);
    void sendJobPostAppliedEmail(JobPostApplicationEmail jobPostApplicationEmail);
    void sendJobPostApplicationCanceledEmail(String to, String fullName, String jobTitle);
}
