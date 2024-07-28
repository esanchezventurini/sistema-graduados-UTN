package org.sistema.graduados.graduados_backend.dto.linkedIn;

public class LinkedInLoginDTO {
    private String code;

    public LinkedInLoginDTO() {
    }

    public LinkedInLoginDTO(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
