package org.sistema.graduados.graduados_backend.dto.login;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;

    private String picture;

    private String fullName;

    private Long expiresIn;

    private Boolean validated;

    private Boolean approved;
}
