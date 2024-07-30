package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Like;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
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
    private final EmailService emailService;
    private final Logger logger;
    private final UserRepository userRepository;

    public PostServiceImpl(PostRepository postRepository, UserService userService, EmailService emailService, UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.emailService = emailService;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
        this.userRepository = userRepository;
    }

    @Override
    public List<Post> getPostsByStatus(PostStatus status) {
        return postRepository.findByStatus(status.getValue());
    }

    @Override
    public List<Post> getPostsByStatusAndByUser(PostStatus status, String userId) {
        var user = userRepository.findById(userId);

        return user.map(value -> postRepository.findByStatusAndAuthor(status.getValue(), value)).orElse(null);
    }

    @Override
    public void approvePost(String postId) {
        var post = postRepository
                .findById(postId)
                .get();

        if(post.getStatus() == PostStatus.PUBLISHED.getValue()) {
            throw new IllegalArgumentException("Post is already approved");
        }

        post.setStatus(PostStatus.PUBLISHED.getValue());
        post.setDateCreated(new Date());

        var author = post.getAuthor();

        emailService.sendPostApprovedEmail(author.getEmail(), author.getFullName(), post.getTitle(), post.getId());

        postRepository.save(post);
    }

    @Override
    public void rejectPost(String postId, String rejectionReason) {
        var post = postRepository
                .findById(postId)
                .get();

        if(post.getStatus() == PostStatus.REJECTED.getValue()) {
            throw new IllegalArgumentException("Post is already rejected");
        }

        post.setStatus(PostStatus.REJECTED.getValue());

        var author = post.getAuthor();

        emailService.sendPostRejectedEmail(author.getEmail(), author.getFullName(), post.getTitle(), rejectionReason);

        postRepository.save(post);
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
            var post = postRepository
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

    @Override
    public Comment editComment(String postId, String commentId, String commentContent) {
        var user = userService.getCurrentUser();

        try {
            var post = postRepository
                    .findById(postId)
                    .get();

            var comment = post
                    .getComments()
                    .stream()
                    .filter(x -> x.getId().equals(commentId))
                    .findFirst();

            if(comment.isEmpty() || !comment.get().getUser().getId().toString().equals(user.getId().toString())) {
                throw new IllegalArgumentException("Comment not found or user is not the author");
            }

            var obtainedComment = comment.get();

            obtainedComment.setContent(commentContent);
            obtainedComment.setEdited(true);

            var updatedComments = post
                    .getComments()
                    .stream()
                    .map(x -> x.getId().equals(commentId) ? obtainedComment : x)
                    .collect(Collectors.toList());

            post.setComments(updatedComments);

            postRepository.save(post);

            return obtainedComment;
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error editing comment in post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void deleteComment(String postId, String commentId) {
        var user = userService.getCurrentUser();

        try {
            var post = postRepository
                    .findById(postId)
                    .get();

            var filteredComments = post
                    .getComments()
                    .stream()
                    .filter(x -> !x.getId().equals(commentId) || !x.getUser().getId().equals(user.getId()))
                    .toList();

            post.setComments(filteredComments);

            postRepository.save(post);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error editing comment in post: " + ex.getMessage());
            throw ex;
        }
    }
}
