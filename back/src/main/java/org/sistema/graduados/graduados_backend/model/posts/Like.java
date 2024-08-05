package org.sistema.graduados.graduados_backend.model.posts;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.mongodb.core.mapping.DBRef;

public class Like {
    @DBRef
    private User user;

    public Like() {
    }

    public Like(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
