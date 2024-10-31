package org.sistema.graduados.graduados_backend.dto.appConfig;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NewConfigDTO {
    private String university;

    private List<String> careers;

    private String logo;

    private String email;
}
