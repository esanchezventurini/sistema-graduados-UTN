package org.sistema.graduados.graduados_backend.dto.posts;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class EditPostDTO {
    private String title;
    private String content;
    private String image;
    private Boolean event;
    private LocalDateTime dayOfEvent;
    private String link;

    public EditPostDTO() {
    }

}
