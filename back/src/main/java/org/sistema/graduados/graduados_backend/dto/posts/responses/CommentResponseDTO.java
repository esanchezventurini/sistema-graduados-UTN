package org.sistema.graduados.graduados_backend.dto.posts.responses;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

import java.time.LocalDateTime;

@Setter
@Getter
public class CommentResponseDTO {
    private String id;

    private UserResponseDTO user;

    private String content;

    private LocalDateTime dateCreated;

    private boolean edited;

}
