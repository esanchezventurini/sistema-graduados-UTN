package org.sistema.graduados.graduados_backend.service;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.CommentResponseDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.PostResponseDTO;
import org.sistema.graduados.graduados_backend.exception.Benefit.BenefitNotFoundException;
import org.sistema.graduados.graduados_backend.exception.Comment.CommentNotFoundException;
import org.sistema.graduados.graduados_backend.exception.Post.*;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorAddingCommentException;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorDeletingCommentException;
import org.sistema.graduados.graduados_backend.exception.Comment.ErrorEditingCommentException;
import org.sistema.graduados.graduados_backend.exception.Event.DateOfEventIncorrectException;
import org.sistema.graduados.graduados_backend.exception.Like.ErrorLikingException;
import org.sistema.graduados.graduados_backend.exception.Like.ErrorUnlikingException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Events.Event;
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
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserService userService;
    private final EmailService emailService;
    private final CommunityService communityService;
    private final UserRepository userRepository;
    private final ModelMapper mapper;


    public PostServiceImpl(PostRepository postRepository,
                           UserService userService,
                           EmailService emailService,
                           UserRepository userRepository,
                           CommunityService communityService) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.emailService = emailService;
        this.communityService = communityService;
        this.userRepository = userRepository;
        this.mapper = new ModelMapper();
        this.mapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT);

    }

    @Override
    public List<PostResponseDTO> getPostsByStatus(PostStatus status) {
        List<Post> posts=postRepository.findByStatusAndBenefitAndCommunity_IdAndCreatedByAdminOrderByDateCreatedDesc(status.getValue(), false,null, false);
        if(!posts.isEmpty()) {
            return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    @Override
    public List<PostResponseDTO> getPostsByStatusAndByUser(PostStatus status, String userId) {
        var user = userRepository.findById(userId);
        if(user.isPresent()) {
            List<Post> posts = user.map(value -> postRepository.findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDesc(status.getValue(),value,false, null)).orElse(null);
            if (!posts.isEmpty()) {
                return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
            }
            else {
                throw new NoPostFindByUserException("No posts found for the user with id: " + userId);
            }
        }
        throw new UserNotFoundException("User not found with id: " + userId);
    }

    @Override
    public List<PostResponseDTO> getPostsByStatusAndByCurrentUser(PostStatus status) {
        var currentUser = userService.getCurrentUser();
        List<Post> posts =postRepository.findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDesc
                (status.getValue(),currentUser,false, null);
            if (!posts.isEmpty()) {
                return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
            }
            else {
                throw new NoPostFindByUserException("No posts found for the user with id: " + currentUser.getId());
            }
    }

    @Override
    public void deletePostOrEvent(String postId) {
        validatePostExistenceAndAuthor(postId);

        postRepository.deleteById(postId);
    }

    @Override
    public void editPost(String postId, EditPostDTO editPost) {
        var post = validatePostExistenceAndAuthor(postId);

        post.setTitle(editPost.getTitle());
        post.setContent(editPost.getContent());
        post.setImage(editPost.getImage());
        post.setLink(editPost.getLink());
        post.setEdited(true);

        postRepository.save(post);
    }

    @Override
    public void approvePost(String postId) {
        var post = validatePostExistence(postId);

        if(post.getStatus() == PostStatus.PUBLISHED.getValue()) {
            throw new PostAlreadyApproveException("Post " + postId +" is already approved");
        }

        post.setStatus(PostStatus.PUBLISHED.getValue());
        post.setDateCreated(LocalDateTime.now());

        var author = post.getAuthor();

        emailService.sendPostApprovedEmail(author.getEmail(), author.getFullName(), post.getTitle(), post.getId());

        postRepository.save(post);
    }

    @Override
    public void rejectPost(String postId, String rejectionReason) {
        var post = validatePostExistence(postId);

        if(post.getStatus() == PostStatus.REJECTED.getValue()) {
            throw new PostAlreadyRejectException("Post " + postId +" is already rejected");
        }

        post.setStatus(PostStatus.REJECTED.getValue());
        post.setRejectionReason(rejectionReason);

        var author = post.getAuthor();

        emailService.sendPostRejectedEmail(author.getEmail(), author.getFullName(), post.getTitle(), rejectionReason);

        postRepository.save(post);
    }

    @Override
    public void approveCommunityPost(String communityId, String postId) {
        validateUserIsCommunityAdmin(communityId);

        approvePost(postId);
    }

    @Override
    public void rejectCommunityPost(String communityId, String postId, String rejectionReason) {
        validateUserIsCommunityAdmin(communityId);

        rejectPost(postId, rejectionReason);
    }

    @Override
    public PostResponseDTO createPost(CreatePostDTO postDTO, String communityId) {
        var currentUser = userService.getCurrentUser();

        Community community = null;

        if(communityId != null) {
            community = communityService.getCommunityById(communityId);

            communityService.validateUserIsCommunityMember(community, currentUser);
        }

        PostStatus postStatus;

        if(communityId != null){
            if(community.isAdmin(currentUser.getId()))
                postStatus = PostStatus.PUBLISHED;
            else
                postStatus = PostStatus.PENDING;
        }
        else if(currentUser.getAdmin())
            postStatus = PostStatus.PUBLISHED;
        else
            postStatus = PostStatus.PENDING;

        var post = new Post(postDTO.getTitle(),
                postDTO.getContent(),
                postDTO.getImage(),
                currentUser,
                LocalDateTime.now(),
                postStatus.getValue(),
                community,
                currentUser.getAdmin(),
                false,
                false,
                postDTO.getLink());

        var postResponse = postRepository.save(post);
        return mapper.map(postResponse, PostResponseDTO.class);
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
           throw new ErrorLikingException("Error liking post " + postId + " : " + ex.getMessage());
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
            throw new ErrorUnlikingException("Error unliking post " + postId + " : " + ex.getMessage());
        }
    }

    @Override
    public CommentResponseDTO addComment(String postId, String commentContent) {
        var post = validatePostExistence(postId);

        var user = userService.getCurrentUser();

        var comment = new Comment(user, commentContent,LocalDateTime.now());

        try {
            post.getComments().add(comment);

            postRepository.save(post);

            return mapper.map(comment, CommentResponseDTO.class);
        } catch (OptimisticLockingFailureException ex) {
           throw new ErrorAddingCommentException("Error adding comment to post " + postId + " : " + ex.getMessage());
        }
    }

    @Override
    public CommentResponseDTO editComment(String postId, String commentId, String commentContent) {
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

            return mapper.map(comment, CommentResponseDTO.class);
        } catch (OptimisticLockingFailureException ex) {
            throw new ErrorEditingCommentException("Error editing comment to post " + postId + " : " + ex.getMessage());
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
            throw new ErrorDeletingCommentException("Error deleting comment to post " + postId + " : " + ex.getMessage());
        }
    }

    @Override
    public List<PostResponseDTO> getPostsByCommunityAndStatus(String communityId, PostStatus status) {
        var community = communityService.getCommunityById(communityId);

        var currentUser = userService.getCurrentUser();

        communityService.validateUserIsCommunityMember(community, currentUser);

        if(status == PostStatus.PENDING)
            communityService.validateUserIsCommunityAdmin(community, currentUser);

        List<Post> posts=postRepository.findByCommunity_IdAndBenefitAndStatusOrderByDateCreatedDesc(communityId, false,status.getValue());
        if (!posts.isEmpty()) {
            return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    @Override
    public List<PostResponseDTO> getAdminPosts() {
        List<Post> news= postRepository.findByCreatedByAdminAndEventAndBenefit(true,false,false);
        List<PostResponseDTO> posts= news.stream().map(post -> mapper.map(post, PostResponseDTO.class)).toList();
        List<PostResponseDTO> events= this.getEventsNotHappenedYet();
        List<PostResponseDTO> newsAndEvents= new ArrayList<>();
        newsAndEvents.addAll(posts);
        newsAndEvents.addAll(events);
        if(newsAndEvents.size()>1) {
            newsAndEvents.sort((x, y) -> y.getDateCreated().compareTo(x.getDateCreated()));
        }
        if (!newsAndEvents.isEmpty()) {
            return newsAndEvents;
        }
        return new ArrayList<>();
    }

    //Events

    @Override
    public PostResponseDTO createEvent(CreatePostDTO eventDTO) {
        if(eventDTO.getDayOfEvent().isBefore(LocalDateTime.now())){
            throw new DateOfEventIncorrectException("The date of the event cannot be before the current date");
        }
        var currentUser = userService.getCurrentUser();
        var event = new Event(new ArrayList<>(), eventDTO.getDayOfEvent(),
                eventDTO.getTitle(),
                eventDTO.getContent(),
                eventDTO.getImage(),
                currentUser,
                LocalDateTime.now(),
                PostStatus.PUBLISHED.getValue(),
                eventDTO.getLink());
        var post =postRepository.save(event);
        return mapper.map(post, PostResponseDTO.class);
    }
    @Override
    public void editEvent(String eventId, EditPostDTO editEventDTO) {
        if(editEventDTO.getDayOfEvent().isBefore(LocalDateTime.now())){
            throw new DateOfEventIncorrectException("The date of the event cannot be before the current date");
        }
        var event = (Event)validatePostExistence(eventId);
        if(!event.getTitle().equals(editEventDTO.getTitle() )||
                !event.getContent().equals(editEventDTO.getContent()) ||
                !event.getDayOfTheEvent().equals(editEventDTO.getDayOfEvent()))
        {
            event.getAttendees().forEach(attendee->emailService.sendChangesOnEvent(attendee.getEmail(),
                    attendee.getFullName(),editEventDTO,event));
        }
        event.setTitle(editEventDTO.getTitle());
        event.setContent(editEventDTO.getContent());
        event.setImage(editEventDTO.getImage());
        event.setLink(editEventDTO.getLink());
        event.setDayOfTheEvent(editEventDTO.getDayOfEvent());
        postRepository.save(event);
    }

    @Override
    public List<PostResponseDTO> getEventsNotHappenedYet() {
        List<Post> events= postRepository.findByEvent(true);
        if (!events.isEmpty()) {
            List<Post> posts=events.stream().filter(x -> ((Event) x).getDayOfTheEvent().isAfter(LocalDateTime.now())).toList();
            return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    @Override
    public List<PostResponseDTO> getEventsHappened() {
        List<Post> events= postRepository.findByEvent(true);
        List<Post> posts=events.stream().filter(x -> ((Event)x).getDayOfTheEvent().isBefore(LocalDateTime.now())).toList();
        if (!posts.isEmpty()) {
            return posts.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
        }
        return new ArrayList<>();
    }

    @Override
    public void addAttendee(String eventId) {
        var event = (Event)validatePostExistence(eventId);
        var currentUser = userService.getCurrentUser();

        if(event.getAttendees().stream().noneMatch(x -> x.getId().equals(currentUser.getId()))) {
            event.getAttendees().add(currentUser);
            postRepository.save(event);
        }
    }

    @Override
    public void removeAttendee(String eventId) {
        var event = (Event)validatePostExistence(eventId);
        var currentUser = userService.getCurrentUser();

        if(event.getAttendees().stream().anyMatch(x -> x.getId().equals(currentUser.getId()))) {
            var updatedAttendees = event.getAttendees()
                    .stream()
                    .filter(x -> !x.getId().equals(currentUser.getId()))
                    .toList();

            event.setAttendees(updatedAttendees);
            postRepository.save(event);
        }
    }

    @Override
    public PostResponseDTO getEvent(String eventId) {
        var event = postRepository.findById(eventId);
            return mapper.map(event, PostResponseDTO.class);
    }


    private Post validatePostExistence(String postId) {
        var post = postRepository
                .findById(postId);

        if(post.isEmpty())
            throw new PostNotFoundException("Post not found");

        return post.get();
    }

    private Post validatePostExistenceAndAuthor(String postId) {
        var post = validatePostExistence(postId);
        var currentUser = userService.getCurrentUser();

        var community = post.getCommunity();
        var userIsCommunityAdmin = community != null && community.isAdmin(currentUser.getId());
        var userIsAuthor = post.getAuthor().getId().equals(currentUser.getId());

        if(!userIsAuthor && !userIsCommunityAdmin) {
            throw new UserUnauthorizedException("This user has no permission to delete this post");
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
            throw new CommentNotFoundException("Comment not found");

        return comment.get();
    }

    private Comment validateCommentExistenceAndAuthor(Post post, String commentId) {
        var comment = validateCommentExistence(post, commentId);

        var currentUser = userService.getCurrentUser();

        if(!comment.getUser().getId().equals(currentUser.getId())) {
            throw new UserUnauthorizedException("The user is not the author of the comment");
        }

        return comment;
    }

    @Override
    public PostResponseDTO createBenefit(CreatePostDTO postDTO) {
        var currentUser = userService.getCurrentUser();

        var post = new Post(postDTO.getTitle(),
                postDTO.getContent(),
                postDTO.getImage(),
                currentUser,
                LocalDateTime.now(),
                PostStatus.PUBLISHED.getValue(),
                null,
                currentUser.getAdmin(),
                false,
                true,
                postDTO.getLink());

        var postResponse = postRepository.save(post);
        return mapper.map(postResponse, PostResponseDTO.class);
    }

    @Override
    public List<PostResponseDTO> getBenefits() {
    List<Post> benefits= postRepository.findByBenefitOrderByDateCreatedDesc(true);
    if (!benefits.isEmpty()) {
        return benefits.stream().map(post -> mapper.map(post, PostResponseDTO.class)).collect(Collectors.toList());
    }
    return new ArrayList<>();
    }

    @Override
    public PostResponseDTO getBenefit(String benefitId) {
        var benefit = postRepository.findById(benefitId);
        if(benefit.isEmpty())
            throw new BenefitNotFoundException("Benefit not found");
        return mapper.map(benefit, PostResponseDTO.class);
    }

    private void validateUserIsCommunityAdmin(String communityId) {
        var currentUser = userService.getCurrentUser();

        var community = communityService.getCommunityById(communityId);

        communityService.validateUserIsCommunityAdmin(community, currentUser);
    }
}
