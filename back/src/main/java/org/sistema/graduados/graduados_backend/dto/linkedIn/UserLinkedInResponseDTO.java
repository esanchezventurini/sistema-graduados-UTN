package org.sistema.graduados.graduados_backend.dto.linkedIn;

import org.sistema.graduados.graduados_backend.dto.login.LoginResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

public class UserLinkedInResponseDTO {
    UserResponseDTO userResponseDTO;
    Boolean isNewUser;
    LoginResponseDTO loginResponseDTO;

    public LoginResponseDTO getLoginResponseDTO() {
        return loginResponseDTO;
    }

    public void setLoginResponseDTO(LoginResponseDTO loginResponseDTO) {
        this.loginResponseDTO = loginResponseDTO;
    }

    public UserResponseDTO getUserResponseDTO() {
        return userResponseDTO;
    }

    public void setUserResponseDTO(UserResponseDTO userResponseDTO) {
        this.userResponseDTO = userResponseDTO;
    }

    public UserLinkedInResponseDTO() {
        isNewUser = false;
    }

    public Boolean getIsNewUser() {
        return isNewUser;
    }

    public void setIsNewUser(Boolean newUser) {
        isNewUser = newUser;
    }
}
