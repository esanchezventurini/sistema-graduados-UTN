package org.sistema.graduados.graduados_backend.controller;

import org.sistema.graduados.graduados_backend.dto.posts.CommentDTO;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.RejectPostDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(
        path = "/api/posts"
)
@CrossOrigin(origins = "http://localhost:3000")
public class PostController {
    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/pending")
    ResponseEntity<List<Post>> getPendingPosts() {
        var pendingPosts = postService.getPostsByStatus(PostStatus.PENDING);

        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/published")
    ResponseEntity<List<Post>> getPublishedPosts() {
        var pendingPosts = postService.getPostsByStatus(PostStatus.PUBLISHED);

        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/published/{userId}")
    ResponseEntity<List<Post>> getPublishedByUserPosts(@PathVariable String userId) {
        var pendingPosts = postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, userId);

        if(pendingPosts == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(pendingPosts);
    }

    @PostMapping()
    ResponseEntity<Post> createPost(@RequestBody CreatePostDTO post) {
        var createdPost = postService.createPost(post, null);

        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{postId}")
    void editPost(@PathVariable String postId, @RequestBody EditPostDTO editPost) {
        postService.editPost(postId, editPost);
    }

    @DeleteMapping("/{postId}")
    void deletePost(@PathVariable String postId) {
        postService.deletePostOrEvent(postId);
    }

    @PostMapping("/{postId}/likes")
    void likePost(@PathVariable String postId) {
        postService.likePost(postId);
    }

    @DeleteMapping("/{postId}/likes")
    void undoLikePost(@PathVariable String postId) {
        postService.undoLikePost(postId);
    }

    @PostMapping("/{postId}/comments")
    ResponseEntity<Comment> addComment(@PathVariable String postId, @RequestBody CommentDTO comment) {
        var commentCreated = postService.addComment(postId, comment.getContent());

        return ResponseEntity.ok(commentCreated);
    }

    @PatchMapping("/{postId}/comments/{commentId}")
    ResponseEntity<Comment> editComment(@PathVariable String postId,
                                        @PathVariable String commentId,
                                        @RequestBody CommentDTO comment) {
        var commentCreated = postService.editComment(postId, commentId, comment.getContent());

        return ResponseEntity.ok(commentCreated);
    }

    @DeleteMapping("/{postId}/comments/{commentId}")
    void deleteComment(@PathVariable String postId,
                                        @PathVariable String commentId) {
        postService.deleteComment(postId, commentId);
    }

    @PatchMapping("/{postId}/approve")
    void approvePost(@PathVariable String postId) {
        postService.approvePost(postId);
    }

    @PatchMapping("/{postId}/reject")
    void rejectPost(@PathVariable String postId, @RequestBody RejectPostDTO rejectPostDTO) {
        postService.rejectPost(postId, rejectPostDTO.getRejectionReason());
    }

    @GetMapping("/newsAndEvents")
    ResponseEntity<List<Post>> getNewsAndEventsPosts() {
        var newsAndEvents = postService.getAdminPosts();

        return ResponseEntity.ok(newsAndEvents);
    }

    @PostMapping("/events")
    ResponseEntity<Event> createEvent(@RequestBody CreatePostDTO eventDTO) {
        var createdEvent = postService.createEvent(eventDTO);
        return ResponseEntity.ok(createdEvent);
    }

    @GetMapping("/events/{eventId}")
    ResponseEntity<Event> getEvent(@PathVariable String eventId) {
        var event = postService.getEvent(eventId);
        return ResponseEntity.ok(event);
    }

    @PutMapping("/events/{eventId}")
    void editEvent(@PathVariable String eventId, @RequestBody EditPostDTO editEventDTO) {
        postService.editEvent(eventId, editEventDTO);
    }

    @PutMapping("/events/{eventId}/addAttendees")
    void addAttendeeEvent(@PathVariable String eventId) {
        postService.addAttendee(eventId);
    }

    @PutMapping("/events/{eventId}/removeAttendees")
    void removeAttendeeEvent(@PathVariable String eventId) {
        postService.removeAttendee(eventId);
    }

}
