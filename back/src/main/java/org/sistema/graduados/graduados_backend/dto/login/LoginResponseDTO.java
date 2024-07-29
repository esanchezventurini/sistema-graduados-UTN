package org.sistema.graduados.graduados_backend.dto.login;

public class LoginResponseDTO {
    private String token;

    private String picture;

    private String fullName;

    private long expiresIn;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(String token, long expiresIn, String picture, String fullName) {
        this.token = token;
        this.expiresIn = expiresIn;
        this.picture = picture;
        this.fullName = fullName;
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

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) { this.picture = picture; }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) { this.fullName = fullName; }
}
