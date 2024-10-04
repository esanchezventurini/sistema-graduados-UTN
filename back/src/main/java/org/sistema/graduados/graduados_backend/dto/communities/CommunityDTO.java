package org.sistema.graduados.graduados_backend.dto.communities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CommunityDTO {
    private String name;
    private String description;
    private String image;
    private Boolean isPrivate;
}
