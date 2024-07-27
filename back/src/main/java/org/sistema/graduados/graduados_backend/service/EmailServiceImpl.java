package org.sistema.graduados.graduados_backend.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;
    private final Logger logger;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
    }

    public void sendPasswordResetEmail(String to, String fullName, String token) {
        MimeMessage message = mailSender.createMimeMessage();
        try {
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject("Sistema de Graduados - Restablecer contraseña");

            String htmlContent = loadHtmlTemplate("templates/ResetPassword.html");

            htmlContent = htmlContent.replace("{{token}}", token);
            htmlContent = htmlContent.replace("{{fullName}}", fullName);

            helper.setText(htmlContent, true);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending reset password email: " + ex.getMessage());
        }
    }

    private String loadHtmlTemplate(String path) throws IOException {
        ClassPathResource resource = new ClassPathResource(path);
        byte[] bytes = StreamUtils.copyToByteArray(resource.getInputStream());
        return new String(bytes, StandardCharsets.UTF_8);
    }
}