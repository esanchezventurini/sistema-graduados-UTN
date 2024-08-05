package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.events.CreateEventDTO;
import org.sistema.graduados.graduados_backend.dto.events.EditEventDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Like;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.EventRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EventService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;
    private final UserService userService;
    private final Logger logger;



    public EventServiceImpl(EventRepository eventRepository, UserService userService) {
        this.eventRepository = eventRepository;
        this.userService = userService;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());

    }


    @Override
    public List<Event> getEventsNotHappenedYet() {
        return eventRepository.findByDayOfTheEventIsAfter(LocalDateTime.now());
    }

    @Override
    public List<Event> getEventsHappened() {
        return eventRepository.findByDayOfTheEventIsBefore(LocalDateTime.now());
    }

    @Override
    public Event createEvent(CreateEventDTO eventDTO) {
        var currentUser = userService.getCurrentUser();
        var post = new Post(eventDTO.getTitle(),
                eventDTO.getContent(),
                eventDTO.getImage(),
                currentUser,
                new Date(),
                PostStatus.PUBLISHED.getValue(),
                null,
                currentUser.getAdmin());
        var event = new Event(post, List.of(currentUser), eventDTO.getDayOfEvent());
        return eventRepository.save(event);
    }

    @Override
    public void editEvent(String eventId, EditEventDTO editEventDTO) {
        var event = validateEventExistence(eventId);
        event.getPost().setTitle(editEventDTO.getTitle());
        event.getPost().setContent(editEventDTO.getContent());
        event.getPost().setImage(editEventDTO.getImage());
        event.setDayOfTheEvent(editEventDTO.getDayOfEventNew());
        eventRepository.save(event);

        //Enviar mail avisando cambio de fecha si ocurre
    }

    @Override
    public void deleteEvent(String eventId) {
        validateEventExistence(eventId);
        eventRepository.deleteById(eventId);
    }

    @Override
    public void likePostEvent(String eventId) {
        var event= validateEventExistence(eventId);
        var currentUser = userService.getCurrentUser();
        var like=new Like(currentUser);

        try {
            if(event.getPost().getLikes()
                    .stream()
                    .anyMatch(x -> x.getUser().getId().equals(currentUser.getId()))) {
                return;
            }

            event.getPost().getLikes().add(like);

            eventRepository.save(event);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error liking event post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void undoLikePostEvent(String eventId) {
        var event = validateEventExistence(eventId);
        var currentUser = userService.getCurrentUser();
        try {
            var updatedLikes = event
                    .getPost()
                    .getLikes()
                    .stream()
                    .filter(x -> !x.getUser().getId().equals(currentUser.getId()))
                    .toList();

            event.getPost().setLikes(updatedLikes);

            eventRepository.save(event);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error liking event post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Comment addComment(String eventId, String commentContent) {
        var event = validateEventExistence(eventId);
        var currentUser = userService.getCurrentUser();
        var comment = new Comment(currentUser,commentContent,new Date());
        try {
            event.getPost().getComments().add(comment);

            eventRepository.save(event);

            return comment;
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error adding comment to event post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Comment editComment(String eventId, String commentId, String commentContent) {
        var event = validateEventExistence(eventId);
        var comment = validateCommentExistenceAndAuthor(event, commentId);
        try {
            comment.setContent(commentContent);
            comment.setEdited(true);

            var updatedComments = event.getPost()
                    .getComments()
                    .stream()
                    .map(x -> x.getId().equals(commentId) ? comment : x)
                    .collect(Collectors.toList());

            event.getPost().setComments(updatedComments);

            eventRepository.save(event);

            return comment;
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error editing comment in event post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void deleteComment(String eventId, String commentId) {
        var event = validateEventExistence(eventId);
        validateCommentExistenceAndAuthor(event, commentId);

        var currentUser = userService.getCurrentUser();

        try {
            var filteredComments = event.getPost()
                    .getComments()
                    .stream()
                    .filter(x -> !x.getId().equals(commentId) || !x.getUser().getId().equals(currentUser.getId()))
                    .toList();

            event.getPost().setComments(filteredComments);

            eventRepository.save(event);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error deleting comment in event post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void addAttendee(String eventId) {
        var event = validateEventExistence(eventId);
        var currentUser = userService.getCurrentUser();

        if(event.getAttendees().stream().noneMatch(x -> x.getId().equals(currentUser.getId()))) {
            event.getAttendees().add(currentUser);
            eventRepository.save(event);
        }

    }

    @Override
    public void removeAttendee(String eventId) {
        var event = validateEventExistence(eventId);
        var currentUser = userService.getCurrentUser();

        if(event.getAttendees().stream().anyMatch(x -> x.getId().equals(currentUser.getId()))) {
            var updatedAttendees = event.getAttendees()
                    .stream()
                    .filter(x -> !x.getId().equals(currentUser.getId()))
                    .toList();

            event.setAttendees(updatedAttendees);
            eventRepository.save(event);
        }
    }

    @Override
    public Event getEvent(String eventId) {
        return validateEventExistence(eventId);
    }

    private Event validateEventExistence(String eventId) {
        var event = eventRepository.findById(eventId);

        if(event.isEmpty())
            throw new NoSuchElementException("Event not found");

        return event.get();
    }

    private Comment validateCommentExistence(Post post, String commentId) {
        var comment = post
                .getComments()
                .stream()
                .filter(x -> x.getId().equals(commentId))
                .findFirst();

        if(comment.isEmpty())
            throw new NoSuchElementException("Comment not found");

        return comment.get();
    }

    private Comment validateCommentExistenceAndAuthor(Event event, String commentId) {
        var comment = validateCommentExistence(event.getPost(), commentId);

        var currentUser = userService.getCurrentUser();

        if(!comment.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("The user is not the author of the comment");
        }

        return comment;
    }


}
