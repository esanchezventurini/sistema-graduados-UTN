package org.sistema.graduados.graduados_backend.service;

import org.sistema.graduados.graduados_backend.dto.ChatRoomResponse;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.sistema.graduados.graduados_backend.model.Chats.ChatRoom;
import org.sistema.graduados.graduados_backend.repository.interfaces.ChatRoomRepository;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatMessageService;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatRoomService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ChatRoomServiceImpl implements ChatRoomService {

    public final ChatRoomRepository chatRoomRepository;
    public final ChatMessageService chatMessageService;

    public ChatRoomServiceImpl(ChatRoomRepository chatRoomRepository, ChatMessageService chatMessageService) {
        this.chatRoomRepository = chatRoomRepository;
        this.chatMessageService = chatMessageService;
    }

    public Optional<String> getChatRoomId(
            String senderId,
            String recipientId,
            boolean createNewRoomIfNotExists
    ){
        return chatRoomRepository.findBySenderIdAndRecipientId(senderId,recipientId)
                .map(ChatRoom::getChatId)
                .or(()->{
                    if (createNewRoomIfNotExists){
                        var chatId = createChatId(senderId, recipientId);
                        return Optional.of(chatId);
                    }
                    return Optional.empty();
                });
    }

    @Override
    public List<ChatRoomResponse> getChatRooms(String senderId) {
        List<ChatRoom> chatRooms = chatRoomRepository.findBySenderId(senderId);
        if(chatRooms.isEmpty()){
            return new ArrayList<>();
        }
        List<ChatRoomResponse> chatRoomResponses = new ArrayList<>();
        chatRooms.forEach(chatRoom -> createChatRoom(chatRoom, chatRoomResponses));
        return chatRoomResponses;
    }

    public void createChatRoom(ChatRoom chatRoom,List<ChatRoomResponse> chatRoomResponses) {
        ChatRoomResponse chatRoomResponse= new ChatRoomResponse();
        chatRoomResponse.setRecipientId(chatRoom.getRecipientId());
        List<ChatMessage> chatMessages = chatMessageService.findChatMessages(chatRoom.getSenderId(),chatRoom.getRecipientId());
        if (chatMessages.isEmpty()) {
            chatRoomResponse.setLastMessage("");
            chatRoomResponse.setSentByMe(false);
        }
        else {
            chatRoomResponse.setLastMessage(chatMessages.getFirst().getContent());
            chatRoomResponse.setSentByMe(chatMessages.getFirst().getSenderId().equals(chatRoom.getSenderId()));
        }
        chatRoomResponses.add(chatRoomResponse);
    }

    private String createChatId(String senderId, String recipientId) {
        var chatId = String.format("%s_%s", senderId, recipientId);
        ChatRoom senderRecipient = new ChatRoom(chatId, senderId, recipientId);
        ChatRoom recipientSender = new ChatRoom(chatId, recipientId, senderId);
        chatRoomRepository.save(senderRecipient);
        chatRoomRepository.save(recipientSender);
        return  chatId;
    }

}
