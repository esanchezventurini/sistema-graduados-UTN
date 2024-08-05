package org.sistema.graduados.graduados_backend.dto.events;

import java.time.LocalDateTime;

public class CreateEventDTO {
    private String title;

    private String content;

    private String image;

    private LocalDateTime dayOfEvent;

    public CreateEventDTO() {
    }

    public CreateEventDTO(String title, String content, String image,LocalDateTime dayOfEvent) {
        this.title = title;
        this.content = content;
        this.image = image;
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

    public LocalDateTime getDayOfEvent() {
        return dayOfEvent;
    }

    public void setDayOfEvent(LocalDateTime dayOfEvent) {
        this.dayOfEvent = dayOfEvent;
    }
}
