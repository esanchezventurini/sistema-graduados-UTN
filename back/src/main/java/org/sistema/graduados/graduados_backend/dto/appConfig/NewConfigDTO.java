package org.sistema.graduados.graduados_backend.dto.appConfig;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class NewConfigDTO {
    private String university;

    private List<String> careers;

    private String logo;

    public NewConfigDTO() {
    }

    public NewConfigDTO(String university, List<String> careers, String logo) {
        this.university = university;
        this.careers = careers;
        this.logo = logo;
    }
}
