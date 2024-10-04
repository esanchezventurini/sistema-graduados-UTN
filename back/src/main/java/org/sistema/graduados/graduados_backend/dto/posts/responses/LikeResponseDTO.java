package org.sistema.graduados.graduados_backend.dto.posts.responses;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

@Setter
@Getter
public class LikeResponseDTO {
    private UserResponseDTO user;

}
