package org.sistema.graduados.graduados_backend.dto.posts;

import java.time.LocalDateTime;

public class EditPostDTO {
    private String title;
    private String content;
    private String image;
    private Boolean isEvent;
    private LocalDateTime dayOfEventNew;


    public EditPostDTO() {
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

    public LocalDateTime getDayOfEventNew() {
        return dayOfEventNew;
    }

    public void setDayOfEventNew(LocalDateTime dayOfEventNew) {
        this.dayOfEventNew = dayOfEventNew;
    }
}
