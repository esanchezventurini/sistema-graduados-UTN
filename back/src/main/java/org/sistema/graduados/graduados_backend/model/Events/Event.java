package org.sistema.graduados.graduados_backend.model.Events;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "events")
public class Event {
    @Id
    private String id;
    private Post post;
    private List<User> attendees;
    private LocalDateTime dayOfTheEvent;


    public Event() {
    }
    public Event(Post post, List<User> attendees, LocalDateTime dayOfTheEvent) {
        this.post = post;
        this.attendees = attendees;
        this.dayOfTheEvent= dayOfTheEvent;
    }
    public Post getPost() {
        return post;
    }
    public void setPost(Post post) {
        this.post = post;
    }
    public List<User> getAttendees() {
        return attendees;
    }
    public void setAttendees(List<User> attendees) {
        this.attendees = attendees;
    }
    public LocalDateTime getDayOfTheEvent() {
        return dayOfTheEvent;
    }
    public void setDayOfTheEvent(LocalDateTime dayOfTheEvent) {
        this.dayOfTheEvent = dayOfTheEvent;
    }

}
