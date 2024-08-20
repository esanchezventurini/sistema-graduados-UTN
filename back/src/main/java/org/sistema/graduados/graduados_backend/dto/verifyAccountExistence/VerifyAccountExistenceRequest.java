package org.sistema.graduados.graduados_backend.dto.verifyAccountExistence;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class VerifyAccountExistenceRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String documentType;

    @NotBlank
    private String documentValue;

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(@NotBlank String documentType) {
        this.documentType = documentType;
    }

    public @NotBlank String getDocumentValue() {
        return documentValue;
    }

    public void setDocumentValue(@NotBlank String documentValue) {
        this.documentValue = documentValue;
    }
}

