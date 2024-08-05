package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Like;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.CommunityService;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.PostService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final EmailService emailService;
    private final CommunityService communityService;
    private final Logger logger;
    private final UserRepository userRepository;

    public PostServiceImpl(PostRepository postRepository,
                           UserService userService,
                           EmailService emailService,
                           UserRepository userRepository,
                           CommunityService communityService) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.emailService = emailService;
        this.communityService = communityService;
        this.logger = Logger.getLogger(UserLinkedInServiceImpl.class.getName());
        this.userRepository = userRepository;
    }

    @Override
    public List<Post> getPostsByStatus(PostStatus status) {
        return postRepository.findByStatusAndCommunity_IdAndCreatedByAdmin(status.getValue(), null, false);
    }

    @Override
    public List<Post> getPostsByStatusAndByUser(PostStatus status, String userId) {
        var user = userRepository.findById(userId);

        return user.map(value -> postRepository.findByStatusAndAuthorAndCommunity_Id(status.getValue(), value, null)).orElse(null);
    }

    @Override
    public void deletePost(String postId) {
        validatePostExistenceAndAuthor(postId);

        postRepository.deleteById(postId);
    }

    public void editPost(String postId, EditPostDTO editPost) {
        var post = validatePostExistenceAndAuthor(postId);

        post.setTitle(editPost.getTitle());
        post.setContent(editPost.getContent());
        post.setImage(editPost.getImage());
        post.setEdited(true);

        postRepository.save(post);
    }

    @Override
    public void approvePost(String postId) {
        var post = validatePostExistence(postId);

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
        var post = validatePostExistence(postId);

        if(post.getStatus() == PostStatus.REJECTED.getValue()) {
            throw new IllegalArgumentException("Post is already rejected");
        }

        post.setStatus(PostStatus.REJECTED.getValue());

        var author = post.getAuthor();

        emailService.sendPostRejectedEmail(author.getEmail(), author.getFullName(), post.getTitle(), rejectionReason);

        postRepository.save(post);
    }

    @Override
    public Post createPost(CreatePostDTO postDTO, String communityId) {
        var currentUser = userService.getCurrentUser();

        Community community = null;

        if(communityId != null) {
            community = communityService.getCommunityById(communityId);
            communityService.validateUserIsCommunityMember(community, currentUser);
        }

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
                postStatus.getValue(),
                community,
                currentUser.getAdmin());

        return postRepository.save(post);
    }

    @Override
    public void likePost(String postId) {
        var post = validatePostExistence(postId);

        var currentUser = userService.getCurrentUser();

        var like = new Like(currentUser);

        try {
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
        var post = validatePostExistence(postId);

        var currentUser = userService.getCurrentUser();

        try {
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
        var post = validatePostExistence(postId);

        var user = userService.getCurrentUser();

        var comment = new Comment(user, commentContent, new Date());

        try {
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
        var post = validatePostExistence(postId);

        var comment = validateCommentExistenceAndAuthor(post, commentId);

        try {
            comment.setContent(commentContent);
            comment.setEdited(true);

            var updatedComments = post
                    .getComments()
                    .stream()
                    .map(x -> x.getId().equals(commentId) ? comment : x)
                    .collect(Collectors.toList());

            post.setComments(updatedComments);

            postRepository.save(post);

            return comment;
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error editing comment in post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public void deleteComment(String postId, String commentId) {
        var post = validatePostExistence(postId);

        validateCommentExistenceAndAuthor(post, commentId);

        var user = userService.getCurrentUser();

        try {
            var filteredComments = post
                    .getComments()
                    .stream()
                    .filter(x -> !x.getId().equals(commentId) || !x.getUser().getId().equals(user.getId()))
                    .toList();

            post.setComments(filteredComments);

            postRepository.save(post);
        } catch (OptimisticLockingFailureException ex) {
            logger.log(java.util.logging.Level.SEVERE, "Error deleting comment in post: " + ex.getMessage());
            throw ex;
        }
    }

    @Override
    public List<Post> getPostsByCommunityAndStatus(String communityId, PostStatus status) {
        var community = communityService.getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        communityService.validateUserIsCommunityMember(community, currentUser);

        return postRepository.findByCommunity_IdAndStatus(communityId, status.getValue());
    }

    @Override
    public List<Post> getAdminPosts() {
        return postRepository.findByCreatedByAdminAndCommunity_Id(true, null);
    }

    private Post validatePostExistence(String postId) {
        var post = postRepository
                .findById(postId);

        if(post.isEmpty())
            throw new NoSuchElementException("Post not found");

        return post.get();
    }

    private Post validatePostExistenceAndAuthor(String postId) {
        var post = validatePostExistence(postId);

        var currentUser = userService.getCurrentUser();

        if(!post.getAuthor().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("The user is not the author of the post");
        }

        return post;
    }

    private Comment validateCommentExistence(Post post, String commentId) {
        var comment = post
                .getComments()
                .stream()
                .filter(x -> x.getId().equals(commentId))
                .findFirst();

        if(comment.isEmpty())
            throw new NoSuchElementException("Comment not found");

        return comment.get();
    }

    private Comment validateCommentExistenceAndAuthor(Post post, String commentId) {
        var comment = validateCommentExistence(post, commentId);

        var currentUser = userService.getCurrentUser();

        if(!comment.getUser().getId().equals(currentUser.getId())) {
            throw new AccessDeniedException("The user is not the author of the comment");
        }

        return comment;
    }
}
