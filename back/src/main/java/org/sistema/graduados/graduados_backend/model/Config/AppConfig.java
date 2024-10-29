package org.sistema.graduados.graduados_backend.model.Config;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@Document(collection = "appConfig")
public class AppConfig {
    @Id
    private String id;

    private String university;

    private List<String> careers;

    private String logo;

    private String email;

    private Boolean isCurrent;

    public AppConfig(String university, List<String> careers, String logo, String email) {
        this.university = university;
        this.careers = careers;
        this.logo = logo;
        this.email = email;
        this.isCurrent = true;
    }
}
