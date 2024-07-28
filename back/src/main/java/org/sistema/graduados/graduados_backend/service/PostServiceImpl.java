package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    @Override
    public List<Post> getPostsByStatus(PostStatus status) {
        return List.of();
    }

    @Override
    public void approvePost(String postId) {

    }

    @Override
    public void rejectPost(String postId) {

    }

    @Override
    public void createPost(String postId) {

    }

    @Override
    public void likePost(String postId) {

    }

    @Override
    public void dislikePost(String postId) {

    }
}
