package org.sistema.graduados.graduados_backend.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.jobPosts.JobPostApplicationEmail;
import org.sistema.graduados.graduados_backend.model.jobPosts.Salary;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@Service
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender mailSender;
    private final Logger logger;

    @Value("${front.app.uri}")
    private String frontAppUri;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
    }

    public void sendPasswordResetEmail(String to, String fullName, String token) {
        try {
            var valuesToReplace = List.of(
                    Map.of("token", token),
                    Map.of("fullName", fullName)
            );

            var htmlContent = createHtmlContent("templates/ResetPassword.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Restablecer contraseña", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending reset password email: " + ex.getMessage());
        }
    }

    @Override
    public void sendPostApprovedEmail(String to, String fullName, String postTitle, String postId) {
        try {
            var redirectUrl = frontAppUri + "/posts/" + postId;

            var valuesToReplace = List.of(
                    Map.of("postTitle", postTitle),
                    Map.of("fullName", fullName),
                    Map.of("redirectUrl", redirectUrl)
            );

            var htmlContent = createHtmlContent("templates/PostApproved.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Publicación aprobada", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending post approval email: " + ex.getMessage());
        }
    }

    @Override
    public void sendPostRejectedEmail(String to, String fullName, String postTitle, String rejectionReason) {
        try {
            var valuesToReplace = List.of(
                    Map.of("postTitle", postTitle),
                    Map.of("fullName", fullName),
                    Map.of("rejectionReason", rejectionReason)
            );

            var htmlContent = createHtmlContent("templates/PostRejected.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Publicación rechazada", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending post rejection email: " + ex.getMessage());
        }
    }


    @Override
    public void sendJobPostAppliedEmail(JobPostApplicationEmail jobPostApplicationEmail) {
        var fullName = jobPostApplicationEmail.getApplicantFullName();

        try {
            List<Map<String, String>> valuesToReplace = new ArrayList<>();
            valuesToReplace.add(Map.of("fullName", fullName));
            valuesToReplace.add(Map.of("jobTitle", jobPostApplicationEmail.getJobPostTitle()));

            var pretendedSalary = jobPostApplicationEmail.getPretendedSalary();

            valuesToReplace.add(Map.of("pretendedSalary", getPretendedSalaryText(pretendedSalary)));

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            var systemCreatedResume = jobPostApplicationEmail.getSystemCreatedResume();

            var resume = jobPostApplicationEmail.getResume();

            String resumeMessage;

            if(resume != null && systemCreatedResume != null) {
                resumeMessage = "Se adjunta un curriculum vitae generado de forma automática por el sistema junto con el CV provisto por el postulante";

                addAttachment(systemCreatedResume, fullName + " - CV autogenerado.pdf", helper);

                addAttachment(resume, fullName + " - CV.pdf", helper);
            }
            else {
                resumeMessage = "Se adjunta el curriculum vitae del postulante";

                if (resume != null) {
                    addAttachment(resume, fullName + " - CV.pdf", helper);
                }
                else{
                    addAttachment(systemCreatedResume, fullName + " - CV.pdf", helper);
                }
            }

            valuesToReplace.add(Map.of("resumeMessage", resumeMessage));

            var htmlContent = createHtmlContent("templates/JobApplication.html", valuesToReplace);

            helper.setTo(jobPostApplicationEmail.getTo());
            helper.setSubject("Sistema de Graduados - Aplicación de trabajo");
            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending job application email: " + ex.getMessage());
            throw new RuntimeException("Error sending job application email: " + ex.getMessage());
        }
    }

    @Override
    public void sendJobPostApplicationCanceledEmail(String to, String fullName, String jobTitle) {
        try {
            var valuesToReplace = List.of(
                    Map.of("fullName", fullName),
                    Map.of("jobTitle", jobTitle)
            );

            var htmlContent = createHtmlContent("templates/CancelJobApply.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Cancelación aplicación de trabajo", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending job application cancellation email: " + ex.getMessage());
            throw new RuntimeException("Error sending job application cancellation email: " + ex.getMessage());
        }
    }

    private MimeMessage setMessageHelper(String mailTo,
                                  String subject,
                                  String htmlContent) throws MessagingException {
        var message = mailSender.createMimeMessage();

        var helper = new MimeMessageHelper(message, true);

        helper.setTo(mailTo);
        helper.setSubject(subject);

        helper.setText(htmlContent, true);

        return message;
    }

    public String createHtmlContent(String template, List<Map<String, String>> replacements) throws IOException {
        String htmlContent = loadHtmlTemplate(template);

        for (Map<String, String> replacement : replacements) {
            for (Map.Entry<String, String> entry : replacement.entrySet()) {
                htmlContent = htmlContent.replace("{{" + entry.getKey() + "}}", entry.getValue());
            }
        }

        return htmlContent;
    }

    private String loadHtmlTemplate(String path) throws IOException {
        ClassPathResource resource = new ClassPathResource(path);
        byte[] bytes = StreamUtils.copyToByteArray(resource.getInputStream());
        return new String(bytes, StandardCharsets.UTF_8);
    }

    @Override
    public void sendUserValidationEmail(String to, String fullName, String token) {
        try {
            String redirectUrl = frontAppUri + "/validateMailUser/" + token;

            var valuesToReplace = List.of(
                    Map.of("fullName", fullName),
                    Map.of("redirectUrl", redirectUrl),
                    Map.of("token", token),
                    Map.of("email", to)
            );

            var htmlContent = createHtmlContent("templates/ValidateUser.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Validar Email", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending user creation email: " + ex.getMessage());
            throw new RuntimeException("Error sending user creation email: " + ex.getMessage());
        }
    }

    @Override
    public void sendUserValidationDocumentEmail(String to, String fullName,String token) {
        try {
            String redirectUrl = frontAppUri + "/validateDocument/" + token ;

            var valuesToReplace = List.of(
                    Map.of("fullName", fullName),
                    Map.of("redirectUrl", redirectUrl),
                    Map.of("email", to)
            );

            var htmlContent = createHtmlContent("templates/ValidateDocumentUser.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Usuario Activado", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending user creation email: " + ex.getMessage());
            throw new RuntimeException("Error sending user creation email: " + ex.getMessage());
        }
    }


    public void sendChangesOnEvent(String email, String fullName, EditPostDTO eventNew, Event eventPre) {
        try {
            var valuesToReplace = List.of(
                    Map.of("fullName", fullName),
                    Map.of("titleNew", eventNew.getTitle()),
                    Map.of("dayOfEventNew", eventNew.getDayOfEvent().getDayOfMonth() + "-" + eventNew.getDayOfEvent().getMonth().getValue() + "-" +eventNew.getDayOfEvent().getYear()),
                    Map.of("timeOfEventNew", eventNew.getDayOfEvent().getHour() + ":" + String.format("%02d", eventNew.getDayOfEvent().getMinute())),
                    Map.of("contentNew", eventNew.getContent()),
                    Map.of("titlePre", eventPre.getTitle()),
                    Map.of("dayOfEventPre", eventPre.getDayOfTheEvent().getDayOfMonth() + "-" + eventPre.getDayOfTheEvent().getMonth().getValue() + "-" + eventPre.getDayOfTheEvent().getYear() ),
                    Map.of("timeOfEventPre", eventPre.getDayOfTheEvent().getHour() + ":" + String.format("%02d", eventPre.getDayOfTheEvent().getMinute())),
                    Map.of("contentPre", eventPre.getContent())
            );

            var htmlContent = createHtmlContent("templates/ChangeEvent.html", valuesToReplace);

            var message = setMessageHelper(email, "Sistema de Graduados - Cambios en el evento", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending change event email: " + ex.getMessage());
            throw new RuntimeException("Error sending change event email: " + ex.getMessage());
        }
    }

    @Override
    public void sendUserRejectedEmail(String to, String fullName, String rejectionReason) {
        try {
            var valuesToReplace = List.of(
                    Map.of("fullName", fullName),
                    Map.of("rejectionReason", rejectionReason)
            );

            var htmlContent = createHtmlContent("templates/UserRejected.html", valuesToReplace);

            var message = setMessageHelper(to, "Sistema de Graduados - Graduado rechazado", htmlContent);

            mailSender.send(message);
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error sending user rejection email: " + ex.getMessage());
            throw new RuntimeException("Error sending user rejection email: " + ex.getMessage());
        }
    }

    private InputStreamSource getInputStreamSource(MultipartFile file) throws IOException {
        InputStream resumeInputStream = file.getInputStream();
        return new ByteArrayResource(resumeInputStream.readAllBytes());
    }

    private void addAttachment(MultipartFile file, String fileName, MimeMessageHelper helper) throws IOException, MessagingException {
        var attachmentSource = getInputStreamSource(file);

        helper.addAttachment(fileName, attachmentSource, "application/pdf");
    }

    private String getPretendedSalaryText(Salary pretendedSalary) {
        if(pretendedSalary != null){
            var df = new DecimalFormat("#,###.00");

            return " El salario pretendido por el postulante es de "
                    + df.format(pretendedSalary.getAmount())
                    + " "
                    + pretendedSalary.getCurrency()
                    + " "
                    + pretendedSalary.getFrequency().getTranslation()
                    + ".";
        }
        else {
            return "";
        }
    }
}