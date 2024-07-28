package org.sistema.graduados.graduados_backend.service.interfaces;

import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;

import java.util.List;

public interface PostService {
    List<Post> getPostsByStatus(PostStatus status);
    void approvePost(String postId);
    void rejectPost(String postId);
    void createPost(String postId);
    void likePost(String postId);
    void dislikePost(String postId);
}
