package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.CommentResponseDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.PostResponseDTO;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;

import java.util.List;


public interface PostService {
    List<PostResponseDTO> getPostsByStatus(PostStatus status);
    List<PostResponseDTO> getPostsByStatusAndByUser(PostStatus status, String userId);
    List<PostResponseDTO> getPostsByStatusAndByCurrentUser(PostStatus status);
    void editPost(String postId, EditPostDTO editPost);
    void deletePostOrEvent(String postId);
    void approvePost(String postId);
    void rejectPost(String postId, String rejectionReason);
    void approveCommunityPost(String communityId, String postId);
    void rejectCommunityPost(String communityId, String postId, String rejectionReason);
    PostResponseDTO createPost(CreatePostDTO post, String communityId);
    void likePost(String postId);
    void undoLikePost(String postId);
    CommentResponseDTO addComment(String postId, String commentContent);
    CommentResponseDTO editComment(String postId, String commentId, String commentContent);
    void deleteComment(String postId, String commentId);
    List<PostResponseDTO> getPostsByCommunityAndStatus(String communityId, PostStatus status);
    List<PostResponseDTO> getAdminPosts();
    PostResponseDTO createEvent(CreatePostDTO eventDTO);
    void editEvent(String eventId, EditPostDTO editEventDTO);
    List<PostResponseDTO> getEventsNotHappenedYet();
    List<PostResponseDTO> getEventsHappened();
    void addAttendee(String eventId);
    void removeAttendee(String eventId);
    PostResponseDTO getEvent(String eventId);
    PostResponseDTO createBenefit(CreatePostDTO postDTO);
    List<PostResponseDTO> getBenefits();
    PostResponseDTO getBenefit(String benefitId);
}
