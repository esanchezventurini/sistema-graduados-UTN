package org.sistema.graduados.graduados_backend.dto.user;

import lombok.Getter;
import lombok.Setter;

public class BasicUserDTO {
    @Getter
    @Setter
    private String id;

    @Getter
    @Setter
    private String firstName;

    @Getter
    @Setter
    private String lastName;

    @Getter
    @Setter
    private String picture;
}
