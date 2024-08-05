package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.events.CreateEventDTO;
import org.sistema.graduados.graduados_backend.dto.events.EditEventDTO;
import org.sistema.graduados.graduados_backend.dto.posts.CommentDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.service.interfaces.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/events"
)
@CrossOrigin(origins = "http://localhost:3000")
public class EventController {
    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/eventsNotHappenedYet")
    ResponseEntity<List<Event>> getEventsNotHappenedYet() {
        return ResponseEntity.ok(eventService.getEventsNotHappenedYet());
    }

    @GetMapping("/eventsHappened")
    ResponseEntity<List<Event>> getEventsHappened() {
        return ResponseEntity.ok(eventService.getEventsHappened());
    }

    @PostMapping()
    ResponseEntity<Event> createEvent(@RequestBody CreateEventDTO eventDTO) {
        var createdEvent = eventService.createEvent(eventDTO);

        return ResponseEntity.ok(createdEvent);
    }

    @GetMapping("/{eventId}")
    ResponseEntity<Event> getEvent(@PathVariable String eventId) {
        var event = eventService.getEvent(eventId);

        return ResponseEntity.ok(event);
    }

    @PutMapping("/{eventId}")
    void editEvent(@PathVariable String eventId, @RequestBody EditEventDTO editEventDTO) {
        eventService.editEvent(eventId, editEventDTO);
    }

    @DeleteMapping("/{eventId}")
    void deleteEvent(@PathVariable String eventId) {
        eventService.deleteEvent(eventId);
    }

    @PostMapping("/{eventId}/likes")
    void likePostEvent(@PathVariable String eventId) {
        eventService.likePostEvent(eventId);
    }

    @DeleteMapping("/{eventId}/likes")
    void undoLikePostEvent(@PathVariable String eventId) {
        eventService.undoLikePostEvent(eventId);
    }

    @PostMapping("/{eventId}/comments")
    ResponseEntity<Comment> addComment(@PathVariable String eventId, @RequestBody CommentDTO comment) {
        var commentCreated = eventService.addComment(eventId, comment.getContent());

        return ResponseEntity.ok(commentCreated);
    }

    @PatchMapping("/{eventId}/comments/{commentId}")
    ResponseEntity<Comment> editComment(@PathVariable String eventId,
                                        @PathVariable String commentId,
                                        @RequestBody CommentDTO comment) {
        var commentCreated = eventService.editComment(eventId, commentId, comment.getContent());

        return ResponseEntity.ok(commentCreated);
    }

    @DeleteMapping("/{eventId}/comments/{commentId}")
    void deleteComment(@PathVariable String eventId,
                       @PathVariable String commentId) {
        eventService.deleteComment(eventId, commentId);
    }

    @PutMapping("/{eventId}/attendees")
    void addAttendeeEvent(@PathVariable String eventId) {
        eventService.addAttendee(eventId);
    }

    @PutMapping("/{eventId}/likes")
    void removeAttendeeEvent(@PathVariable String eventId) {
        eventService.removeAttendee(eventId);
    }

}
