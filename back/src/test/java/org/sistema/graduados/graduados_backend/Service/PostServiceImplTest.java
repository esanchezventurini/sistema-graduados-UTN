package org.sistema.graduados.graduados_backend.Service;

import org.bson.types.ObjectId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.sistema.graduados.graduados_backend.dto.posts.CreatePostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.EditPostDTO;
import org.sistema.graduados.graduados_backend.dto.posts.responses.PostResponseDTO;
import org.sistema.graduados.graduados_backend.exception.Post.NoPostFindByUserException;
import org.sistema.graduados.graduados_backend.exception.User.UserNotFoundException;
import org.sistema.graduados.graduados_backend.model.Events.Event;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.sistema.graduados.graduados_backend.model.posts.Comment;
import org.sistema.graduados.graduados_backend.model.posts.Post;
import org.sistema.graduados.graduados_backend.model.posts.PostStatus;
import org.sistema.graduados.graduados_backend.repository.interfaces.PostRepository;
import org.sistema.graduados.graduados_backend.repository.interfaces.UserRepository;
import org.sistema.graduados.graduados_backend.service.PostServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.CommunityService;
import org.sistema.graduados.graduados_backend.service.interfaces.EmailService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class PostServiceImplTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private UserService userService;

    @Mock
    private EmailService emailService;

    @Mock
    private CommunityService communityService;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private PostServiceImpl postService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        postService = new PostServiceImpl(postRepository, userService, emailService, userRepository, communityService);
    }

    @Test
    public void testGetPostsByStatus() {
        List<Post> posts = List.of(new Post());
        when(postRepository.findByStatusAndBenefitAndCommunity_IdAndCreatedByAdminOrderByDateCreatedDesc(anyInt(), anyBoolean(), any(), anyBoolean())).thenReturn(posts);

        List<PostResponseDTO> result = postService.getPostsByStatus(PostStatus.PUBLISHED);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByStatusAndBenefitAndCommunity_IdAndCreatedByAdminOrderByDateCreatedDesc(anyInt(), anyBoolean(), any(), anyBoolean());
    }

    @Test
    public void testGetPostsByStatusAndByUser_UserNotFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, "userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testGetPostsByStatusAndByUser_NoPostsFound() {
        when(userRepository.findById(anyString())).thenReturn(Optional.of(new User()));
        when(postRepository.findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDesc(anyInt(), any(), anyBoolean(), any())).thenReturn(new ArrayList<>());

        assertThrows(NoPostFindByUserException.class, () -> postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, "userId"));

        verify(userRepository, times(1)).findById("userId");
    }

    @Test
    public void testGetPostsByStatusAndByUser_Success() {
        User user = new User();
        List<Post> posts = List.of(new Post());
        when(userRepository.findById(anyString())).thenReturn(Optional.of(user));
        when(postRepository.findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDesc(anyInt(), eq(user), anyBoolean(), any())).thenReturn(posts);

        List<PostResponseDTO> result = postService.getPostsByStatusAndByUser(PostStatus.PUBLISHED, "userId");

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(userRepository, times(1)).findById("userId");
        verify(postRepository, times(1)).findByStatusAndAuthorAndBenefitAndCommunity_IdOrderByDateCreatedDesc(anyInt(), eq(user), anyBoolean(), any());
    }

    @Test
    public void testDeletePostOrEvent() {
        Post post = new Post();
        User user = new User();
        user.setId(new ObjectId());
        post.setAuthor(user);
        when(userService.getCurrentUser()).thenReturn(user);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        doNothing().when(postRepository).deleteById(anyString());

        postService.deletePostOrEvent("postId");

        verify(postRepository, times(1)).deleteById("postId");
    }

    @Test
    public void testEditPost() {
        Post post = new Post();
        User user = new User();
        user.setId(new ObjectId());
        post.setAuthor(user);
        when(userService.getCurrentUser()).thenReturn(user);
        EditPostDTO editPostDTO = new EditPostDTO();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.editPost("postId", editPostDTO);

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testApprovePost() {
        Post post = new Post();
        post.setId("postId");
        post.setTitle("Title test");
        post.setStatus(PostStatus.PENDING.getValue());
        User author = new User();
        author.setEmail("test@example.com");
        author.setFirstName("Test");
        author.setLastName("User");
        post.setAuthor(author);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.approvePost("postId");

        assertEquals(PostStatus.PUBLISHED.getValue(), post.getStatus());
        verify(emailService, times(1)).sendPostApprovedEmail(eq("test@example.com"),
                eq("Test User"), eq("Title test"),eq("postId"));
        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testRejectPost() {
        Post post = new Post();
        post.setTitle("Title");
        post.setStatus(PostStatus.PENDING.getValue());
        User author = new User();
        author.setEmail("test@example.com");
        author.setFirstName("Test");
        author.setLastName("User");
        post.setAuthor(author);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.rejectPost("postId", "Rejection Reason");

        assertEquals(PostStatus.REJECTED.getValue(), post.getStatus());
        verify(emailService, times(1)).sendPostRejectedEmail(eq("test@example.com"),
                eq("Test User"), eq("Title"), eq("Rejection Reason"));
        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testCreatePost() {
        CreatePostDTO postDTO = new CreatePostDTO();
        User currentUser = new User();
        currentUser.setAdmin(true);
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(new Post());

        PostResponseDTO result = postService.createPost(postDTO, null);

        assertNotNull(result);
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    public void testLikePost() {
        Post post = new Post();
        post.setLikes(new ArrayList<>());
        User currentUser = new User();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.likePost("postId");

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testUndoLikePost() {
        Post post = new Post();
        post.setLikes(new ArrayList<>());
        User currentUser = new User();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.undoLikePost("postId");

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testAddComment() {
        Post post = new Post();
        Comment comment = new Comment();
        comment.setId("commentId");
        User user = new User();
        user.setId(new ObjectId());
        comment.setUser(user);
        post.setComments(new ArrayList<>());
        post.getComments().add(comment);
        when(userService.getCurrentUser()).thenReturn(user);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.addComment("postId", "commentContent");

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testEditComment() {
        Post post = new Post();
        Comment comment = new Comment();
        comment.setId("commentId");
        User user = new User();
        user.setId(new ObjectId());
        comment.setUser(user);
        post.setComments(List.of(comment));
        when(userService.getCurrentUser()).thenReturn(user);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.editComment("postId", "commentId", "commentContent");

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testDeleteComment() {
        Post post = new Post();
        Comment comment = new Comment();
        comment.setId("commentId");
        User user = new User();
        user.setId(new ObjectId());
        comment.setUser(user);
        post.setComments(List.of(comment));
        when(userService.getCurrentUser()).thenReturn(user);
        when(postRepository.findById(anyString())).thenReturn(Optional.of(post));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        postService.deleteComment("postId", "commentId");

        verify(postRepository, times(1)).save(post);
    }

    @Test
    public void testGetPostsByCommunityAndStatus() {
        List<Post> posts = List.of(new Post());
        when(communityService.getCommunityById(anyString())).thenReturn(new Community());
        when(userService.getCurrentUser()).thenReturn(new User());
        when(postRepository.findByCommunity_IdAndBenefitAndStatusOrderByDateCreatedDesc(anyString(), anyBoolean(), anyInt())).thenReturn(posts);

        List<PostResponseDTO> result = postService.getPostsByCommunityAndStatus("communityId", PostStatus.PUBLISHED);

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByCommunity_IdAndBenefitAndStatusOrderByDateCreatedDesc(anyString(), anyBoolean(), anyInt());
    }

    @Test
    public void testGetAdminPosts() {
        List<Post> posts = List.of(new Post());
        when(postRepository.findByCreatedByAdminAndEventAndBenefit(anyBoolean(), anyBoolean(), anyBoolean())).thenReturn(posts);

        List<PostResponseDTO> result = postService.getAdminPosts();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByCreatedByAdminAndEventAndBenefit(anyBoolean(), anyBoolean(), anyBoolean());
    }

    @Test
    public void testCreateEvent() {
        CreatePostDTO eventDTO = new CreatePostDTO();
        eventDTO.setDayOfEvent(LocalDateTime.now().plusDays(1));
        User currentUser = new User();
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Event.class))).thenReturn(new Event());

        PostResponseDTO result = postService.createEvent(eventDTO);

        assertNotNull(result);
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    public void testEditEvent() {
        EditPostDTO editEventDTO = new EditPostDTO();
        editEventDTO.setDayOfEvent(LocalDateTime.now().plusDays(1));
        Event event = new Event();
        event.setTitle("Title");
        event.setAttendees(new ArrayList<>());
        when(postRepository.findById(anyString())).thenReturn(Optional.of(event));
        when(postRepository.save(any(Post.class))).thenReturn(event);

        postService.editEvent("eventId", editEventDTO);

        verify(postRepository, times(1)).save(event);
    }

    @Test
    public void testGetEventsNotHappenedYet() {
        Event event = new Event();
        event.setDayOfTheEvent(LocalDateTime.now().plusDays(2));
        List<Post> events = List.of(event);

        when(postRepository.findByEvent(anyBoolean())).thenReturn(events);

        List<PostResponseDTO> result = postService.getEventsNotHappenedYet();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByEvent(anyBoolean());
    }

    @Test
    public void testGetEventsHappened() {
        Event event = new Event();
        event.setDayOfTheEvent(LocalDateTime.now().minusDays(2));
        List<Post> events = List.of(event);
        when(postRepository.findByEvent(anyBoolean())).thenReturn(events);

        List<PostResponseDTO> result = postService.getEventsHappened();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByEvent(anyBoolean());
    }

    @Test
    public void testAddAttendee() {
        Event event = new Event();
        event.setAttendees(new ArrayList<>());
        User currentUser = new User();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(event));
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(event);

        postService.addAttendee("eventId");

        verify(postRepository, times(1)).save(event);
    }

    @Test
    public void testRemoveAttendee() {
        Event event = new Event();
        event.setId("eventId");
        User currentUser = new User();
        currentUser.setId(new ObjectId());
        event.setAttendees(List.of(currentUser));
        when(postRepository.findById(anyString())).thenReturn(Optional.of(event));
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(event);

        postService.removeAttendee("eventId");

        verify(postRepository, times(1)).save(event);
    }

    @Test
    public void testGetEvent() {
        Event event = new Event();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(event));

        PostResponseDTO result = postService.getEvent("eventId");

        assertNotNull(result);
        verify(postRepository, times(1)).findById("eventId");
    }

    @Test
    public void testCreateBenefit() {
        CreatePostDTO postDTO = new CreatePostDTO();
        User currentUser = new User();
        currentUser.setAdmin(true);
        when(userService.getCurrentUser()).thenReturn(currentUser);
        when(postRepository.save(any(Post.class))).thenReturn(new Post());

        PostResponseDTO result = postService.createBenefit(postDTO);

        assertNotNull(result);
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    public void testGetBenefits() {
        List<Post> benefits = List.of(new Post());
        when(postRepository.findByBenefitOrderByDateCreatedDesc(anyBoolean())).thenReturn(benefits);

        List<PostResponseDTO> result = postService.getBenefits();

        assertNotNull(result);
        assertFalse(result.isEmpty());
        verify(postRepository, times(1)).findByBenefitOrderByDateCreatedDesc(anyBoolean());
    }

    @Test
    public void testGetBenefit() {
        Post benefit = new Post();
        when(postRepository.findById(anyString())).thenReturn(Optional.of(benefit));

        PostResponseDTO result = postService.getBenefit("benefitId");

        assertNotNull(result);
        verify(postRepository, times(1)).findById("benefitId");
    }
}