package org.sistema.graduados.graduados_backend.service.interfaces;


import org.sistema.graduados.graduados_backend.dto.ChatRoomResponse;

import java.util.List;
import java.util.Optional;

public interface ChatRoomService {
    Optional<String> getChatRoomId(
            String senderId,
            String recipientId,
            boolean createNewRoomIfNotExists
    );

    List<ChatRoomResponse> getChatRooms(String senderId);

}
