package org.sistema.graduados.graduados_backend.model.posts;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;
import java.util.Date;

public class Comment {
    @Id
    private String id;

    @DBRef
    private User user;

    private String content;

    private LocalDateTime dateCreated;

    private boolean edited;

    public Comment() {
    }

    public Comment(User user, String content, LocalDateTime dateCreated) {
        id = ObjectId.get().toHexString();
        this.user = user;
        this.content = content;
        this.dateCreated = dateCreated;
    }

    public String getContent() {
        return content;
    }

    public String getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUser(User user) {
        this.user = user;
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
