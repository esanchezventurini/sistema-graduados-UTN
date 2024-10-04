package org.sistema.graduados.graduados_backend.dto.linkedIn;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

@Setter
@Getter
public class UserLinkedInResponseDTO {
    UserResponseDTO userResponseDTO;
    Boolean isNewUser;
    LoginResponseDTO loginResponseDTO;

    public UserLinkedInResponseDTO() {
        isNewUser = false;
    }

}
