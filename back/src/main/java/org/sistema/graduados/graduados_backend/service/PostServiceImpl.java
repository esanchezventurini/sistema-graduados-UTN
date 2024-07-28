package org.sistema.graduados.graduados_backend.service;

import org.apache.juli.logging.Log;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Like;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final Logger logger;

    public PostServiceImpl(PostRepository postRepository, UserService userService) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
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
        var currentUser = userService.getCurrentUser();

        var like = new Like(currentUser);

        try {
            Post post = postRepository
                    .findById(postId)
                    .get();

            if(post.getLikes()
                    .stream()
                    .anyMatch(x -> x.getUser().getId().equals(currentUser.getId()))) {
                return;
            }

            post.getLikes().add(like);

            postRepository.save(post);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error liking post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void undoLikePost(String postId) {
        var currentUser = userService.getCurrentUser();

        try {
            Post post = postRepository
                    .findById(postId)
                    .get();

            var updatedLikes = post
                    .getLikes()
                    .stream()
                    .filter(x -> !x.getUser().getId().equals(currentUser.getId()))
                    .toList();

            post.setLikes(updatedLikes);

            postRepository.save(post);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error liking post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public Comment addComment(String postId, String commentContent) {
        var user = userService.getCurrentUser();

        var comment = new Comment(user, commentContent, new Date());

        try {
            Post post = postRepository
                    .findById(postId)
                    .get();

            post.getComments().add(comment);

            postRepository.save(post);

            return comment;
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error adding comment to post: " + ex.getMessage());
            throw ex;
        }
    }
}
