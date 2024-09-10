package org.sistema.graduados.graduados_backend.controller;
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

@RestController
@RequestMapping(
        path = "/api/chat"
)
@CrossOrigin(origins = "http://localhost:3000")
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
        return ResponseEntity.ok(chatMessageService.findChatMessages(
                senderId,
                recipientId
        ));
    }

    @GetMapping("/messages/{senderId}")
    public ResponseEntity<List<ChatRoomResponse>> findChatMessages(
            @PathVariable("senderId") String senderId) {
        return ResponseEntity.ok(chatRoomService.getChatRooms(senderId));
    }


    @PostMapping()
    public void processMessage(@RequestBody ChatMessage chatMessage){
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
    }
}