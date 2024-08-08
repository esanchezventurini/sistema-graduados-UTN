package org.sistema.graduados.graduados_backend.dto.posts;

import java.time.LocalDateTime;

public class CreatePostDTO {
    private String title;

    private String content;

    private String image;

    private Boolean isEvent;

    private LocalDateTime dayOfEvent;

    public CreatePostDTO() {
    }

    public CreatePostDTO(String title, String content, String image, Boolean isEvent, LocalDateTime dayOfEvent) {
        this.title = title;
        this.content = content;
        this.image = image;
        this.isEvent = isEvent;
        this.dayOfEvent = dayOfEvent;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Boolean getEvent() {
        return isEvent;
    }

    public void setEvent(Boolean event) {
        isEvent = event;
    }

    public LocalDateTime getDayOfEvent() {
        return dayOfEvent;
    }

    public void setDayOfEvent(LocalDateTime dayOfEvent) {
        this.dayOfEvent = dayOfEvent;
    }
}
