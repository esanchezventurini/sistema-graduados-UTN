package org.sistema.graduados.graduados_backend.dto.resetPassword;

public class UpdatePasswordDTO {
    private String email;
    private String token;
    private String newPassword;

    public UpdatePasswordDTO() {
    }

    public UpdatePasswordDTO(String email, String token, String newPassword) {
        this.email = email;
        this.token = token;
        this.newPassword = newPassword;
    }

    public String getEmail() {
        return email;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public String getToken() {
        return token;
    }
}
