package org.sistema.graduados.graduados_backend.model.Events;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@Document(collection = "posts")
public class Event extends Post{
    private List<User> attendees;
    private LocalDateTime dayOfTheEvent;

    public Event(List<User> attendees, LocalDateTime dayOfTheEvent,
                 String title, String content, String image, User author, LocalDateTime dateCreated, Integer status, String link) {
        super(title, content, image, author, dateCreated, status,null, true,true,false, link);
        this.attendees = attendees;
        this.dayOfTheEvent= dayOfTheEvent;
    }
}
