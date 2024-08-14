package org.sistema.graduados.graduados_backend.dto.posts.responses;

import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

public class LikeResponseDTO {
    private UserResponseDTO user;

    public UserResponseDTO getUser() {
        return user;
    }

    public void setUser(UserResponseDTO user) {
        this.user = user;
    }
}
