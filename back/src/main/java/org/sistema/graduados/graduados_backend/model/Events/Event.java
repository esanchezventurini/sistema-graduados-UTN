package org.sistema.graduados.graduados_backend.model.Events;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Document(collection = "posts")
public class Event extends Post{
    @Id
    private String id;
    private List<User> attendees;
    private LocalDateTime dayOfTheEvent;


    public Event() {
    }
    public Event(List<User> attendees, LocalDateTime dayOfTheEvent,
                 String title, String content, String image, User author, LocalDateTime dateCreated, Integer status) {
        super(title, content, image, author, dateCreated, status,null, true,true);
        this.attendees = attendees;
        this.dayOfTheEvent= dayOfTheEvent;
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
