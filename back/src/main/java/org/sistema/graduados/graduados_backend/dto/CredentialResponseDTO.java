package org.sistema.graduados.graduados_backend.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class CredentialResponseDTO {
    private String firstName;
    private String lastName;
    private String  documentType;
    private String documentValue;
    private String image;
    private String university;
    private String career;
    private LocalDate dayOfGraduated;
    private String qrCodeImage;
    private String token;
}
