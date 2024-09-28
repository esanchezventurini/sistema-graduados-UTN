package org.sistema.graduados.graduados_backend.dto;

import lombok.Getter;
import lombok.Setter;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;

@Setter
@Getter
public class ChatRoomResponse {
    private UserResponseDTO recipient;
    private ChatMessage lastMessage;
    private Boolean sentByMe;

}
