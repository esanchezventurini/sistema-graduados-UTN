package org.sistema.graduados.graduados_backend.model.posts;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.sistema.graduados.graduados_backend.model.communities.Community;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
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

    private boolean event;

    private boolean benefit;

    private String link;

    public Post(String title, String content, String image, User author, LocalDateTime dateCreated, Integer status,
                Community community, boolean createdByAdmin, boolean event,boolean benefit, String link) {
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
        this.event = event;
        this.benefit = benefit;
        this.link = link;
    }
}