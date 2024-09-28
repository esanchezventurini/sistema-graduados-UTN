package org.sistema.graduados.graduados_backend.controller;
import lombok.extern.slf4j.Slf4j;
import org.sistema.graduados.graduados_backend.dto.ChatRoomResponse;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.sistema.graduados.graduados_backend.model.Chats.ChatNotification;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatMessageService;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(
        path = "/api/chat"
)
public class ChatController {
    private final ChatMessageService chatMessageService;
    private final SimpMessagingTemplate messagingTemplate;
    private final ChatRoomService chatRoomService;

    @Autowired
    public ChatController(ChatMessageService chatMessageService, SimpMessagingTemplate messagingTemplate, ChatRoomService chatRoomService) {
        this.chatMessageService = chatMessageService;
        this.messagingTemplate = messagingTemplate;
        this.chatRoomService = chatRoomService;
    }

    @GetMapping("/messages/{senderId}/{recipientId}")
    public ResponseEntity<List<ChatMessage>> findChatMessages(
            @PathVariable("senderId") String senderId,
            @PathVariable("recipientId") String recipientId) {
        log.info("Request to get chat messages between sender {} and recipient {}", senderId, recipientId);
        List<ChatMessage> chatMessages = chatMessageService.findChatMessages(senderId, recipientId);
        log.info("Chat messages of sender {} and recipient {} obtained successfully",senderId,recipientId);
        return ResponseEntity.ok(chatMessages);
    }

    @GetMapping("/messages/{senderId}")
    public ResponseEntity<List<ChatRoomResponse>> findChatMessages(
            @PathVariable("senderId") String senderId) {
        log.info("Request to get chat messages for sender {}", senderId);
        List<ChatRoomResponse> chatRoomResponses = chatRoomService.getChatRooms(senderId);
        log.info("Chat messages of sender {} obtained successfully",senderId);
        return ResponseEntity.ok(chatRoomResponses);
    }


    @PostMapping()
    public void processMessage(@RequestBody ChatMessage chatMessage){
        log.info("Request to process chat message");
        ChatMessage saveMsg=chatMessageService.save(chatMessage);
        messagingTemplate.convertAndSendToUser(
                chatMessage.getRecipientId(),
                "/queue/messages",
                new ChatNotification(
                        saveMsg.getId(),
                        saveMsg.getSenderId(),
                        saveMsg.getRecipientId(),
                        saveMsg.getContent()
                )
        );
        log.info("Chat message processed successfully");
    }
}