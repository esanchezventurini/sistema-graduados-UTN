package org.sistema.graduados.graduados_backend.service.interfaces;

public interface EmailService {
    void sendPasswordResetEmail(String to, String fullName, String token);
}
