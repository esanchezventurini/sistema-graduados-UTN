package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;

    public PostServiceImpl(PostRepository postRepository, UserService userService) {
        this.postRepository = postRepository;
        this.userService = userService;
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
    public Post createPost(CreatePostDTO postDTO) {
        var currentUser = userService.getCurrentUser();

        PostStatus postStatus;

        if(currentUser.getAdmin()) {
            postStatus = PostStatus.PUBLISHED;
        }
        else {
            postStatus = PostStatus.PENDING;
        }

        var post = new Post(postDTO.getTitle(),
                postDTO.getContent(),
                postDTO.getImage(),
                currentUser,
                new Date(),
                postStatus.getValue());

        return postRepository.save(post);
    }

    @Override
    public void likePost(String postId) {

    }

    @Override
    public void dislikePost(String postId) {

    }
}
