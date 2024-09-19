package org.sistema.graduados.graduados_backend.dto.posts;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class CreatePostDTO {
    private String title;

    private String content;

    private String image;

    private Boolean event;

    private LocalDateTime dayOfEvent;

    private String link;

    public CreatePostDTO() {
    }

    public CreatePostDTO(String title, String content, String image, Boolean event, LocalDateTime dayOfEvent, String link) {
        this.title = title;
        this.content = content;
        this.image = image;
        this.event = event;
        this.dayOfEvent = dayOfEvent;
        this.link = link;
    }

}
