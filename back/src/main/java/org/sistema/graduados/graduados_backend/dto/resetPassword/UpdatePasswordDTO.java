package org.sistema.graduados.graduados_backend.dto.resetPassword;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UpdatePasswordDTO {
    private String email;
    private String token;
    private String newPassword;
}
