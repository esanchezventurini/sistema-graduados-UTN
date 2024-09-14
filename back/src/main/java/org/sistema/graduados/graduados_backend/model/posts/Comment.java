package org.sistema.graduados.graduados_backend.model.posts;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
public class Comment {
    @Id
    private String id;

    @DBRef
    private User user;

    private String content;

    private LocalDateTime dateCreated;

    private boolean edited;

    public Comment(User user, String content, LocalDateTime dateCreated) {
        id = ObjectId.get().toHexString();
        this.user = user;
        this.content = content;
        this.dateCreated = dateCreated;
    }
}
