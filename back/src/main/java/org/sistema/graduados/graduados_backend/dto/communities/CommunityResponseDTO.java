package org.sistema.graduados.graduados_backend.dto.communities;

import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Users.User;
import org.springframework.data.mongodb.core.mapping.DBRef;

import java.util.List;

public class CommunityResponseDTO {

    private String id;

    private String name;

    private String description;

    private String image;

    private boolean isPrivate;

    private List<UserResponseDTO> members;

    private List<UserResponseDTO> administrators;

    private List<UserResponseDTO> pendingMembers;

    private UserResponseDTO founder;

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

    public boolean getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }

    public List<UserResponseDTO> getMembers() {
        return members;
    }

    public void setMembers(List<UserResponseDTO> members) {
        this.members = members;
    }

    public List<UserResponseDTO> getAdministrators() {
        return administrators;
    }

    public void setAdministrators(List<UserResponseDTO> administrators) {
        this.administrators = administrators;
    }

    public List<UserResponseDTO> getPendingMembers() {
        return pendingMembers;
    }

    public void setPendingMembers(List<UserResponseDTO> pendingMembers) {
        this.pendingMembers = pendingMembers;
    }

    public UserResponseDTO getFounder() {
        return founder;
    }

    public void setFounder(UserResponseDTO founder) {
        this.founder = founder;
    }
}
