package org.sistema.graduados.graduados_backend.dto.posts.responses;

import org.sistema.graduados.graduados_backend.dto.communities.CommunityResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

public class PostResponseDTO {
    private String id;

    private String title;

    private String content;

    private String image;

    private Boolean event;

    private LocalDateTime dateCreated;

    private UserResponseDTO author;

    private List<CommentResponseDTO> comments;

    private List<LikeResponseDTO> likes;

    private Integer status;

    private String rejectionReason;

    private boolean edited;

    private boolean createdByAdmin;

    private CommunityResponseDTO community;

    private List<UserResponseDTO> attendees;

    private LocalDateTime dayOfTheEvent;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Boolean getEvent() {
        return event;
    }

    public void setEvent(Boolean eventBool) {
        event = eventBool;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public UserResponseDTO getAuthor() {
        return author;
    }

    public void setAuthor(UserResponseDTO author) {
        this.author = author;
    }

    public List<CommentResponseDTO> getComments() {
        return comments;
    }

    public void setComments(List<CommentResponseDTO> comments) {
        this.comments = comments;
    }

    public List<LikeResponseDTO> getLikes() {
        return likes;
    }

    public void setLikes(List<LikeResponseDTO> likes) {
        this.likes = likes;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    public boolean isEdited() {
        return edited;
    }

    public void setEdited(boolean edited) {
        this.edited = edited;
    }

    public boolean isCreatedByAdmin() {
        return createdByAdmin;
    }

    public void setCreatedByAdmin(boolean createdByAdmin) {
        this.createdByAdmin = createdByAdmin;
    }

    public CommunityResponseDTO getCommunity() {
        return community;
    }

    public void setCommunity(CommunityResponseDTO community) {
        this.community = community;
    }

    public List<UserResponseDTO> getAttendees() {
        return attendees;
    }

    public void setAttendees(List<UserResponseDTO> attendees) {
        this.attendees = attendees;
    }

    public LocalDateTime getDayOfTheEvent() {
        return dayOfTheEvent;
    }

    public void setDayOfTheEvent(LocalDateTime dayOfTheEvent) {
        this.dayOfTheEvent = dayOfTheEvent;
    }
}
