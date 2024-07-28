package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;

    public PostServiceImpl(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    public List<Post> getPostsByStatus(PostStatus status) {
        return postRepository.findByStatus(status.getValue());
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
