package org.sistema.graduados.graduados_backend.dto;

import org.bson.types.ObjectId;

public class UserResponseDTO {
    private ObjectId id;

    private String firstName;

    private String lastName;

    private String picture;

    private String email;

    private String userLinkedinId;

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserLinkedinId() {
        return userLinkedinId;
    }

    public void setUserLinkedinId(String userLinkedinId) {
        this.userLinkedinId = userLinkedinId;
    }
}