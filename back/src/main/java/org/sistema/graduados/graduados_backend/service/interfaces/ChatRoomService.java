package org.sistema.graduados.graduados_backend.service.interfaces;


import java.util.Optional;

public interface ChatRoomService {
    Optional<String> getChatRoomId(
            String senderId,
            String recipientId,
            boolean createNewRoomIfNotExists
    );
}
