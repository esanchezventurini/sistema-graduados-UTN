package org.sistema.graduados.graduados_backend.controller;

import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.posts.CommentDTO;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.RejectObjectDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.CommentResponseDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.PostResponseDTO;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(
        path = "/api/posts"
)
public class PostController {
    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/pending")
    ResponseEntity<List<PostResponseDTO>> getPendingPosts() {
        log.info("Request to get pending posts");
        var pendingPosts = postService.getPostsByStatus(PostStatus.PENDING);
        log.info("Pending posts obtained successfully");
        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/published")
    ResponseEntity<List<PostResponseDTO>> getPublishedPosts() {
        log.info("Request to get published posts");
        var pendingPosts = postService.getPostsByStatus(PostStatus.PUBLISHED);
        log.info("Published posts obtained successfully");
        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/rejected")
    ResponseEntity<List<PostResponseDTO>> getRejectedPosts() {
        log.info("Request to get rejected posts");
        var rejectedPosts = postService.getPostsByStatus(PostStatus.REJECTED);
        log.info("Rejected posts obtained successfully");
        return ResponseEntity.ok(rejectedPosts);
    }

    @GetMapping("/published/{userId}")
    ResponseEntity<List<PostResponseDTO>> getPublishedByUserPosts(@PathVariable String userId) {
        log.info("Request to get published posts by user with id {} ", userId);
        var pendingPosts = postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, userId);
        log.info("Published posts by user obtained successfully");
        return ResponseEntity.ok(pendingPosts);
    }

    @PostMapping()
    ResponseEntity<PostResponseDTO> createPost(@RequestBody CreatePostDTO post) {
        log.info("Request to create a new post");
        var createdPost = postService.createPost(post, null);
        log.info("New post created successfully");
        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{postId}")
    void editPost(@PathVariable String postId, @RequestBody EditPostDTO editPost) {
        log.info("Request to edit post with id {}", postId);
        postService.editPost(postId, editPost);
        log.info("Post with id {} edited successfully", postId);
    }

    @DeleteMapping("/{postId}")
    void deletePost(@PathVariable String postId) {
        log.info("Request to delete post with id {}", postId);
        postService.deletePostOrEvent(postId);
        log.info("Post with id {} deleted successfully", postId);
    }

    @PostMapping("/{postId}/likes")
    void likePost(@PathVariable String postId) {
        log.info("Request to like post with id {}", postId);
        postService.likePost(postId);
        log.info("Post with id {} liked successfully", postId);
    }

    @DeleteMapping("/{postId}/likes")
    void undoLikePost(@PathVariable String postId) {
        log.info("Request to undo like post with id {}", postId);
        postService.undoLikePost(postId);
        log.info("Post with id {} unliked successfully", postId);
    }

    @PostMapping("/{postId}/comments")
    ResponseEntity<CommentResponseDTO> addComment(@PathVariable String postId, @RequestBody CommentDTO comment) {
        log.info("Request to add comment to post with id {}", postId);
        var commentCreated = postService.addComment(postId, comment.getContent());
        log.info("Comment added successfully");
        return ResponseEntity.ok(commentCreated);
    }

    @PatchMapping("/{postId}/comments/{commentId}")
    ResponseEntity<CommentResponseDTO> editComment(@PathVariable String postId,
                                        @PathVariable String commentId,
                                        @RequestBody CommentDTO comment) {
        log.info("Request to edit comment with id {} from post with id {}", commentId, postId);
        var commentCreated = postService.editComment(postId, commentId, comment.getContent());
        log.info("Comment with id {} from post with id {} edited successfully", commentId, postId);

        return ResponseEntity.ok(commentCreated);
    }

    @DeleteMapping("/{postId}/comments/{commentId}")
    void deleteComment(@PathVariable String postId,
                                        @PathVariable String commentId) {
        log.info("Request to delete comment with id {} from post with id {}", commentId, postId);
        postService.deleteComment(postId, commentId);
        log.info("Comment with id {} from post with id {} deleted successfully", commentId, postId);
    }

    @PatchMapping("/{postId}/approve")
    void approvePost(@PathVariable String postId) {
        log.info("Request to approve post with id {}", postId);
        postService.approvePost(postId);
        log.info("Post with id {} approved successfully", postId);
    }

    @PatchMapping("/{postId}/reject")
    void rejectPost(@PathVariable String postId, @RequestBody RejectObjectDTO rejectObjectDTO) {
        log.info("Request to reject post with id {}", postId);
        postService.rejectPost(postId, rejectObjectDTO.getRejectionReason());
        log.info("Post with id {} rejected successfully", postId);
    }

    @GetMapping("/newsAndEvents")
    ResponseEntity<List<PostResponseDTO>> getNewsAndEventsPosts() {
        log.info("Request to get news and events");
        var newsAndEvents = postService.getAdminPosts();
        log.info("News and events obtained successfully");
        return ResponseEntity.ok(newsAndEvents);
    }

    @PostMapping("/events")
    ResponseEntity<PostResponseDTO> createEvent(@RequestBody CreatePostDTO eventDTO) {
        log.info("Request to create a new event");
        var createdEvent = postService.createEvent(eventDTO);
        log.info("New event created successfully");
        return ResponseEntity.ok(createdEvent);
    }

    @GetMapping("/events/{eventId}")
    ResponseEntity<PostResponseDTO> getEvent(@PathVariable String eventId) {
        log.info("Request to get event with id {}", eventId);
        var event = postService.getEvent(eventId);
        log.info("Event with id {} obtained successfully", eventId);
        return ResponseEntity.ok(event);
    }

    @PutMapping("/events/{eventId}")
    void editEvent(@PathVariable String eventId, @RequestBody EditPostDTO editEventDTO) {
        log.info("Request to edit event with id {}", eventId);
        postService.editEvent(eventId, editEventDTO);
        log.info("Event with id {} edited successfully", eventId);
    }

    @PutMapping("/events/{eventId}/addAttendees")
    void addAttendeeEvent(@PathVariable String eventId) {
        log.info("Request to add attendee to event with id {}", eventId);
        postService.addAttendee(eventId);
        log.info("Attendee added successfully to event with id {}", eventId);
    }

    @PutMapping("/events/{eventId}/removeAttendees")
    void removeAttendeeEvent(@PathVariable String eventId) {
        log.info("Request to remove attendee from event with id {}", eventId);
        postService.removeAttendee(eventId);
        log.info("Attendee removed successfully from event with id {}", eventId);
    }

    @PostMapping("/benefits")
    ResponseEntity<PostResponseDTO> createBenefit(@RequestBody CreatePostDTO benefit) {
        log.info("Request to create a new benefit");
        var createdBenefit = postService.createBenefit(benefit);
        log.info("New benefit created successfully");
        return ResponseEntity.ok(createdBenefit);
    }

    @GetMapping("/benefits")
    ResponseEntity<List<PostResponseDTO>> getBenefits() {
        log.info("Request to get benefits");
        var benefits = postService.getBenefits();
        log.info("Benefits obtained successfully");
        return ResponseEntity.ok(benefits);
    }

    @GetMapping("/benefits/{benefitId}")
    ResponseEntity<PostResponseDTO> getBenefit(@PathVariable String benefitId) {
        log.info("Request to get benefit with id {}", benefitId);
        var benefit = postService.getBenefit(benefitId);
        log.info("Benefit with id {} obtained successfully", benefitId);
        return ResponseEntity.ok(benefit);
    }

    @GetMapping("/pending/{userId}")
    ResponseEntity<List<PostResponseDTO>> getPendingPostsByUserId(@PathVariable String userId) {
        log.info("Request to get pending posts by user with id {}", userId);
        var pendingPosts = postService.getPostsByStatusAndByUser(PostStatus.PENDING, userId);
        log.info("Pending posts obtained successfully by user with id {}", userId);
        return ResponseEntity.ok(pendingPosts);
    }

    @GetMapping("/posts/{userId}")
    ResponseEntity<List<PostResponseDTO>> getPostsByUserId(@PathVariable String userId) {
        log.info("Request to get posts by user with id {}", userId);
        var pendingPosts = postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, userId);
        log.info("Posts obtained successfully by user with id {}", userId);
        return ResponseEntity.ok(pendingPosts);
    }
}
