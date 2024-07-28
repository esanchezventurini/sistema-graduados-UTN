package org.sistema.graduados.graduados_backend.dto.login;

public class LoginResponseDTO {
    private String token;

    private long expiresIn;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, long expiresIn) {
        this.token = token;
        this.expiresIn = expiresIn;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(long expiresIn) {
        this.expiresIn = expiresIn;
    }
}
