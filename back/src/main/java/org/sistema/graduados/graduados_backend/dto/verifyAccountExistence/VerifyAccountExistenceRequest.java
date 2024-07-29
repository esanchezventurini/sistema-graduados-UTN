package org.sistema.graduados.graduados_backend.dto.verifyAccountExistence;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class VerifyAccountExistenceRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, max = 8)
    private String dni;

    public @Email @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@Email @NotBlank String email) {
        this.email = email;
    }

    public @NotBlank @Size(min = 8, max = 8) String getDni() {
        return dni;
    }

    public void setDni(@NotBlank @Size(min = 8, max = 8) String dni) {
        this.dni = dni;
    }
}

