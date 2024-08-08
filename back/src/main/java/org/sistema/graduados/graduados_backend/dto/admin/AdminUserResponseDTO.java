package org.sistema.graduados.graduados_backend.dto.admin;

import org.bson.types.ObjectId;

public class AdminUserResponseDTO {
    private ObjectId id;

    private String firstName;

    private String lastName;

    private String email;

    public AdminUserResponseDTO() {}

    public String getId() {
        return this.id.toString();
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
