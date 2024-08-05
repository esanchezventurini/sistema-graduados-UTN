package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.events.CreateEventDTO;
import org.sistema.graduados.graduados_backend.dto.events.EditEventDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.posts.Comment;

import java.util.List;

public interface EventService {
    List<Event> getEventsNotHappenedYet();
    List<Event> getEventsHappened();
    Event createEvent(CreateEventDTO createEventDTO);
    void editEvent(String eventId, EditEventDTO editEventDTO);
    void deleteEvent(String eventId);
    void likePostEvent(String eventId);
    void undoLikePostEvent(String eventId);
    Comment addComment(String eventId, String commentContent);
    Comment editComment(String eventId, String commentId, String commentContent);
    void deleteComment(String eventId, String commentId);
    void addAttendee(String eventId);
    void removeAttendee(String eventId);
    Event getEvent(String eventId);

}
