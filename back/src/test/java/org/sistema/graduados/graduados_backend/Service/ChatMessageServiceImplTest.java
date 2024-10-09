package org.sistema.graduados.graduados_backend.Service;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.sistema.graduados.graduados_backend.exception.Chat.ChatRoomNotFoundException;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.sistema.graduados.graduados_backend.repository.interfaces.ChatMessageRepository;
import org.sistema.graduados.graduados_backend.service.ChatMessageServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatRoomService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@SpringBootTest
@ActiveProfiles("test")
public class ChatMessageServiceImplTest {

    @Mock
    private ChatMessageRepository chatMessageRepository;

    @Mock
    private ChatRoomService chatRoomService;

    private ChatMessageServiceImpl chatMessageService;

    @BeforeEach
    public void setUp() {
        chatMessageService = new ChatMessageServiceImpl(chatMessageRepository, chatRoomService);
    }

    @Test
    public void testSave_Success() {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setSenderId("senderId");
        chatMessage.setRecipientId("recipientId");

        when(chatRoomService.getChatRoomId("senderId", "recipientId", true)).thenReturn(Optional.of("chatId"));
        when(chatMessageRepository.save(chatMessage)).thenReturn(chatMessage);

        ChatMessage savedMessage = chatMessageService.save(chatMessage);

        assertNotNull(savedMessage);
        assertEquals("chatId", savedMessage.getChatId());
        verify(chatRoomService, times(1)).getChatRoomId("senderId", "recipientId", true);
        verify(chatMessageRepository, times(1)).save(chatMessage);
    }

    @Test
    public void testSave_ChatRoomNotFound() {
        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setSenderId("senderId");
        chatMessage.setRecipientId("recipientId");

        when(chatRoomService.getChatRoomId("senderId", "recipientId", true)).thenReturn(Optional.empty());

        assertThrows(ChatRoomNotFoundException.class, () -> chatMessageService.save(chatMessage));
        verify(chatRoomService, times(1)).getChatRoomId("senderId", "recipientId", true);
        verify(chatMessageRepository, never()).save(chatMessage);
    }

    @Test
    public void testFindChatMessages_Success() {
        String senderId = "senderId";
        String recipientId = "recipientId";
        List<ChatMessage> expectedMessages = new ArrayList<>();
        expectedMessages.add(new ChatMessage());

        when(chatRoomService.getChatRoomId(senderId, recipientId, false)).thenReturn(Optional.of("chatId"));
        when(chatMessageRepository.findByChatIdOrderByTimestampDesc("chatId")).thenReturn(expectedMessages);

        List<ChatMessage> actualMessages = chatMessageService.findChatMessages(senderId, recipientId);

        assertNotNull(actualMessages);
        assertEquals(expectedMessages.size(), actualMessages.size());
        verify(chatRoomService, times(1)).getChatRoomId(senderId, recipientId, false);
        verify(chatMessageRepository, times(1)).findByChatIdOrderByTimestampDesc("chatId");
    }

    @Test
    public void testFindChatMessages_ChatRoomNotFound() {
        String senderId = "senderId";
        String recipientId = "recipientId";

        when(chatRoomService.getChatRoomId(senderId, recipientId, false)).thenReturn(Optional.empty());

        List<ChatMessage> actualMessages = chatMessageService.findChatMessages(senderId, recipientId);

        assertNotNull(actualMessages);
        assertTrue(actualMessages.isEmpty());
        verify(chatRoomService, times(1)).getChatRoomId(senderId, recipientId, false);
        verify(chatMessageRepository, never()).findByChatIdOrderByTimestampDesc(anyString());
    }
}