package org.sistema.graduados.graduados_backend.dto.communities;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

import java.util.List;

@Getter
@Setter
public class CommunityResponseDTO {

    private String id;

    private String name;

    private String description;

    private String image;

    private Boolean isPrivate;

    private List<UserResponseDTO> members;

    private List<UserResponseDTO> administrators;

    private List<UserResponseDTO> pendingMembers;

    private UserResponseDTO founder;
}
