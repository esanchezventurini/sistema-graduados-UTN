package org.sistema.graduados.graduados_backend.Service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.sistema.graduados.graduados_backend.dto.ChatRoomResponse;
import org.sistema.graduados.graduados_backend.dto.login.UserResponseDTO;
import org.sistema.graduados.graduados_backend.model.Chats.ChatMessage;
import org.sistema.graduados.graduados_backend.model.Chats.ChatRoom;
import org.sistema.graduados.graduados_backend.repository.interfaces.ChatRoomRepository;
import org.sistema.graduados.graduados_backend.service.ChatRoomServiceImpl;
import org.sistema.graduados.graduados_backend.service.interfaces.ChatMessageService;
import org.sistema.graduados.graduados_backend.service.interfaces.UserService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@ActiveProfiles("test")
public class ChatRoomServiceImplTest {

    @Mock
    private ChatRoomRepository chatRoomRepository;

    @Mock
    private ChatMessageService chatMessageService;

    @Mock
    private UserService userService;

    private ChatRoomServiceImpl chatRoomService;

    @BeforeEach
    public void setUp() {
        chatRoomService = new ChatRoomServiceImpl(chatRoomRepository, chatMessageService, userService);
    }

    @Test
    public void testGetChatRoomId_RoomExists() {
        String senderId = "senderId";
        String recipientId = "recipientId";
        String chatId = "chatId";

        when(chatRoomRepository.findBySenderIdAndRecipientId(senderId, recipientId))
                .thenReturn(Optional.of(new ChatRoom(chatId, senderId, recipientId)));

        Optional<String> result = chatRoomService.getChatRoomId(senderId, recipientId, false);

        assertTrue(result.isPresent());
        assertEquals(chatId, result.get());
        verify(chatRoomRepository, times(1)).findBySenderIdAndRecipientId(senderId, recipientId);
    }

    @Test
    public void testGetChatRoomId_RoomDoesNotExist_CreateNew() {
        String senderId = "senderId";
        String recipientId = "recipientId";
        String chatId = "senderId_recipientId";

        when(chatRoomRepository.findBySenderIdAndRecipientId(senderId, recipientId))
                .thenReturn(Optional.empty());

        Optional<String> result = chatRoomService.getChatRoomId(senderId, recipientId, true);

        assertTrue(result.isPresent());
        assertEquals(chatId, result.get());
        verify(chatRoomRepository, times(1)).findBySenderIdAndRecipientId(senderId, recipientId);
        verify(chatRoomRepository, times(2)).save(any(ChatRoom.class));
    }

    @Test
    public void testGetChatRoomId_RoomDoesNotExist_DoNotCreateNew() {
        String senderId = "senderId";
        String recipientId = "recipientId";

        when(chatRoomRepository.findBySenderIdAndRecipientId(senderId, recipientId))
                .thenReturn(Optional.empty());

        Optional<String> result = chatRoomService.getChatRoomId(senderId, recipientId, false);

        assertFalse(result.isPresent());
        verify(chatRoomRepository, times(1)).findBySenderIdAndRecipientId(senderId, recipientId);
        verify(chatRoomRepository, never()).save(any(ChatRoom.class));
    }

    @Test
    public void testGetChatRooms_NoRooms() {
        String senderId = "senderId";

        when(chatRoomRepository.findBySenderId(senderId)).thenReturn(new ArrayList<>());

        List<ChatRoomResponse> result = chatRoomService.getChatRooms(senderId);

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(chatRoomRepository, times(1)).findBySenderId(senderId);
    }

    @Test
    public void testGetChatRooms_WithRooms() {
        String senderId = "senderId";
        String recipientId = "recipientId";
        ChatRoom chatRoom = new ChatRoom("chatId", senderId, recipientId);
        List<ChatRoom> chatRooms = List.of(chatRoom);
        ChatMessage lastMessage = new ChatMessage();
        lastMessage.setSenderId(senderId);

        when(chatRoomRepository.findBySenderId(senderId)).thenReturn(chatRooms);
        when(userService.getUserById(recipientId)).thenReturn(new UserResponseDTO());
        when(chatMessageService.findChatMessages(senderId, recipientId)).thenReturn(List.of(lastMessage));

        List<ChatRoomResponse> result = chatRoomService.getChatRooms(senderId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(lastMessage, result.getFirst().getLastMessage());
        assertTrue(result.getFirst().getSentByMe());
        verify(chatRoomRepository, times(1)).findBySenderId(senderId);
        verify(userService, times(1)).getUserById(recipientId);
        verify(chatMessageService, times(1)).findChatMessages(senderId, recipientId);
    }
}