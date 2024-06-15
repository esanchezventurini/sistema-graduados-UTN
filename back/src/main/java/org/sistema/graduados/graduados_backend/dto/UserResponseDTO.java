package org.sistema.graduados.graduados_backend.dto;

import org.bson.types.ObjectId;

public class UserResponseDTO {
    private ObjectId id;
    private String name;
    private String email;

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}