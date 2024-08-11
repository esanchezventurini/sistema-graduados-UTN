package org.sistema.graduados.graduados_backend.dto.posts.responses;

import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

import java.time.LocalDateTime;

public class CommentResponseDTO {
    private String id;

    private UserResponseDTO user;

    private String content;

    private LocalDateTime dateCreated;

    private boolean edited;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public UserResponseDTO getUser() {
        return user;
    }

    public void setUser(UserResponseDTO user) {
        this.user = user;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public boolean isEdited() {
        return edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }
}
