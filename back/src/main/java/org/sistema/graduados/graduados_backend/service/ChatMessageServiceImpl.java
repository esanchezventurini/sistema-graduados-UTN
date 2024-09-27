package org.sistema.graduados.graduados_backend.service;

import lombok.AllArgsConstructor;
import org.sistema.graduados.graduados_backend.exception.Chat.ChatRoomNotFoundException;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.sistema.graduados.graduados_backend.repository.interfaces.ChatMessageRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatMessageService;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatRoomService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class ChatMessageServiceImpl implements ChatMessageService {
    private final ChatMessageRepository chatMessageRepository;
    private final ChatRoomService chatRoomService;

    @Override
    public ChatMessage save(ChatMessage chatMessage){
        var chatId=  chatRoomService.getChatRoomId(chatMessage.getSenderId(),
                chatMessage.getRecipientId(),
                true)
                .orElseThrow(()-> new ChatRoomNotFoundException("Chat Room not found"));
        chatMessage.setChatId(chatId);
        chatMessageRepository.save(chatMessage);
        return chatMessage;
    }

    @Override
    public List<ChatMessage> findChatMessages(String senderId, String recipientId){
        var chatId = chatRoomService.getChatRoomId(senderId,recipientId,false);
        return chatId.map(chatMessageRepository::findByChatIdOrderByTimestampDesc).orElse(new ArrayList<>());
    }

}
