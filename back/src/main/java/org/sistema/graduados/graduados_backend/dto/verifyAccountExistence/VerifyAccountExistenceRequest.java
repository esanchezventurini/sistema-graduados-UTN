package org.sistema.graduados.graduados_backend.dto.verifyAccountExistence;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class VerifyAccountExistenceRequest {
    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String documentType;

    @NotBlank
    private String documentValue;
}

