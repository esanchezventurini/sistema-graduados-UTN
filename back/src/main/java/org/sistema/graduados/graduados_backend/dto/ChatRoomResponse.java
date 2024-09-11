package org.sistema.graduados.graduados_backend.dto;

import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;

public class ChatRoomResponse {
    private UserResponseDTO recipient;
    private ChatMessage lastMessage;
    private Boolean sentByMe;

    public UserResponseDTO getRecipient() {
        return recipient;
    }

    public void setRecipient(UserResponseDTO recipient) {
        this.recipient = recipient;
    }

    public ChatMessage getLastMessage() {
        return lastMessage;
    }

    public void setLastMessage(ChatMessage lastMessage) {
        this.lastMessage = lastMessage;
    }

    public Boolean getSentByMe() {
        return sentByMe;
    }

    public void setSentByMe(Boolean sentByMe) {
        this.sentByMe = sentByMe;
    }
}
