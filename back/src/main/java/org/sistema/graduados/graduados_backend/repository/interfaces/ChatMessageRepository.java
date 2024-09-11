package org.sistema.graduados.graduados_backend.repository.interfaces;

import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ChatMessageRepository extends MongoRepository<ChatMessage, String> {

    List<ChatMessage> findByChatIdOrderByTimestampDesc(String s);

}
