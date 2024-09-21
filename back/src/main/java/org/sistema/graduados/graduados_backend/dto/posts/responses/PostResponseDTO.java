package org.sistema.graduados.graduados_backend.dto.posts.responses;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.communities.CommunityResponseDTO;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
public class PostResponseDTO {
    private String id;

    private String title;

    private String content;

    private String image;

    private Boolean event;

    private String link;

    private Boolean benefit;

    private LocalDateTime dateCreated;

    private UserResponseDTO author;

    private List<CommentResponseDTO> comments;

    private List<LikeResponseDTO> likes;

    private Integer status;

    private String rejectionReason;

    private boolean edited;

    private boolean createdByAdmin;

    private CommunityResponseDTO community;

    private List<UserResponseDTO> attendees;

    private LocalDateTime dayOfTheEvent;

}
