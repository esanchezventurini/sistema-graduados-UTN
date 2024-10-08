package org.sistema.graduados.graduados_backend.model.communities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "communities")
@Getter
@Setter
@NoArgsConstructor
public class Community {
    @Id
    private String id;
    private String name;
    private String description;
    private String image;
    private Boolean isPrivate;

    @DBRef
    private User founder;

    @DBRef
    private List<User> members;

    @DBRef
    private List<User> administrators;

    @DBRef
    private List<User> pendingMembers;

    public Community(String name, String description, String image, User creator, Boolean isPrivate) {
        this.name = name;
        this.description = description;
        this.image = image;
        this.isPrivate = isPrivate;
        this.members = new ArrayList<>();
        this.administrators = new ArrayList<>();
        this.pendingMembers = new ArrayList<>();
        this.founder = creator;
        members.add(creator);
        administrators.add(creator);
    }

    public boolean isMember(ObjectId userId) {
        return members.stream().anyMatch(user -> user.getId().equals(userId));
    }

    public boolean isAdmin(ObjectId userId) {
        return administrators.stream().anyMatch(user -> user.getId().equals(userId));
    }

    public boolean isFounder(ObjectId userId) {
        return founder.getId().equals(userId);
    }

    public void addMember(User user) {
        members.add(user);
    }

    public void addPendingMember(User user) {
        pendingMembers.add(user);
    }

    public void addAdmin(User user) {
        administrators.add(user);
    }
}
