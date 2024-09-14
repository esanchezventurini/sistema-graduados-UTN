package org.sistema.graduados.graduados_backend.model.communities;

import org.bson.types.ObjectId;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document(collection = "communities")
public class Community {
    @Id
    private String id;
    private String name;
    private String description;
    private String image;
    private boolean isPrivate;

    @DBRef
    private User founder;

    @DBRef
    private List<User> members;

    @DBRef
    private List<User> administrators;

    @DBRef
    private List<User> pendingMembers;

    public Community() {
    }

    public Community(String name, String description, String image, User creator, boolean isPrivate) {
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public List<User> getMembers() {
        return members;
    }

    public void setMembers(List<User> members) {
        this.members = members;
    }

    public void addMember(User user) {
        members.add(user);
    }

    public void removeMember(User user) {
        members.remove(user);
    }

    public List<User> getAdministrators() {
        return administrators;
    }

    public boolean getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }

    public List<User> getPendingMembers() {
        return pendingMembers;
    }

    public void setPendingMembers(List<User> pendingMembers) {
        this.pendingMembers = pendingMembers;
    }

    public void addPendingMember(User user) {
        pendingMembers.add(user);
    }

    public User getFounder() {
        return founder;
    }

    public void setAdministrators(List<User> updatedAdmins) {
        this.administrators = updatedAdmins;
    }

    public void addAdmin(User user) {
        administrators.add(user);
    }
}
