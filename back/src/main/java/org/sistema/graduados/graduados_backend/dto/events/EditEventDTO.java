package org.sistema.graduados.graduados_backend.dto.events;

import java.time.LocalDateTime;

public class EditEventDTO {
    private String title;

    private String content;

    private String image;

    private LocalDateTime dayOfEventNew;

    public EditEventDTO() {
    }

    public EditEventDTO(String title, String content, String image,LocalDateTime dayOfEventNew) {
        this.title = title;
        this.content = content;
        this.image = image;
        this.dayOfEventNew=dayOfEventNew;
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

    public LocalDateTime getDayOfEventNew() {
        return dayOfEventNew;
    }

    public void setDayOfEventNew(LocalDateTime dayOfEventNew) {
        this.dayOfEventNew = dayOfEventNew;
    }
}

