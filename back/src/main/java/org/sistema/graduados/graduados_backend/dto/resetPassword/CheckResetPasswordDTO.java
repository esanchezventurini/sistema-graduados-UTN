package org.sistema.graduados.graduados_backend.dto.resetPassword;

public class CheckResetPasswordDTO {
    private String email;
    private String token;

    public CheckResetPasswordDTO() {
    }

    public CheckResetPasswordDTO(String email, String token) {
        this.email = email;
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public String getToken() {
        return token;
    }
}
