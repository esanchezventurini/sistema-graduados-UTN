package org.sistema.graduados.graduados_backend.dto.verifyAccountExistence;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class VerifyAccountExistenceResponse {
    private Boolean emailAvailable;
    private Boolean dniAvailable;
}