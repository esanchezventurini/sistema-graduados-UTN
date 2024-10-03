package org.sistema.graduados.graduados_backend.dto.posts;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class EditPostDTO {
    private String title;
    private String content;
    private String image;
    private Boolean event;
    private LocalDateTime dayOfEvent;
    private String link;

}
