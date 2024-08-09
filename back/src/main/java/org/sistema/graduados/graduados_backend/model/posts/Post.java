package org.sistema.graduados.graduados_backend.model.posts;

import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Document(collection = "posts")
public class Post {
    @Id
    private String id;

    private String title;

    private String content;

    private String image;

    @DBRef
    private User author;

    private LocalDateTime dateCreated;

    private List<Comment> comments;

    private List<Like> likes;

    private Integer status;

    private String rejectionReason;

    private boolean edited;

    private boolean createdByAdmin;

    @DBRef
    private Community community;

    private boolean isEvent;

    public Post() { }

    public Post(String title, String content, String image, User author, LocalDateTime dateCreated, Integer status,
                Community community, boolean createdByAdmin,boolean isEvent) {
        this.title = title;
        this.content = content;
        this.image = image;
        this.author = author;
        this.dateCreated = dateCreated;
        this.comments = new ArrayList<>();
        this.likes = new ArrayList<>();
        this.status = status;
        this.createdByAdmin = createdByAdmin;
        this.rejectionReason = "";
        this.edited = false;
        this.community = community;
        this.isEvent=isEvent;
    }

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

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public List<Like> getLikes() {
        return likes;
    }

    public void setLikes(List<Like> likes) {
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

    public Community getCommunity() {
        return community;
    }

    public void setCommunity(Community community) {
        this.community = community;
    }

    public boolean isCreatedByAdmin() {
        return createdByAdmin;
    }

    public void setCreatedByAdmin(boolean createdByAdmin) {
        this.createdByAdmin = createdByAdmin;
    }

    public boolean isEvent() {
        return isEvent;
    }

    public void setEvent(boolean event) {
        isEvent = event;
    }
}
