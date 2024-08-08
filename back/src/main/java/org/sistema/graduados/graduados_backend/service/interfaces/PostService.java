package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;

import java.util.List;

public interface PostService {
    List<Post> getPostsByStatus(PostStatus status);
    List<Post> getPostsByStatusAndByUser(PostStatus status, String userId);
    void editPost(String postId, EditPostDTO editPost);
    void deletePostOrEvent(String postId);
    void approvePost(String postId);
    void rejectPost(String postId, String rejectionReason);
    Post createPost(CreatePostDTO post, String communityId);
    void likePost(String postId);
    void undoLikePost(String postId);
    Comment addComment(String postId, String commentContent);
    Comment editComment(String postId, String commentId, String commentContent);
    void deleteComment(String postId, String commentId);
    List<Post> getPostsByCommunityAndStatus(String communityId, PostStatus status);
    List<Post> getAdminPosts();

    Event createEvent(CreatePostDTO eventDTO);

    void editEvent(String eventId, EditPostDTO editEventDTO);

    List<Post> getEventsNotHappenedYet();

    List<Post> getEventsHappened();

    void addAttendee(String eventId);

    void removeAttendee(String eventId);

    Event getEvent(String eventId);
}
