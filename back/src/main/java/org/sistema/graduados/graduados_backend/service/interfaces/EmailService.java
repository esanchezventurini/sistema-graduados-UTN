package org.sistema.graduados.graduados_backend.service.interfaces;

public interface EmailService {
    void sendPasswordResetEmail(String to, String fullName, String token);
    void sendPostApprovedEmail(String to, String fullName, String postTitle, String postId);
    void sendPostRejectedEmail(String to, String fullName, String postTitle, String rejectionReason);
    void sendUserValidationEmail(String to, String fullName, String token);
}
