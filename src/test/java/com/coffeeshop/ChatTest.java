package com.coffeeshop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ChatTest {

    private ChatService chatService;

    @BeforeEach
    void setUp() {
        chatService = new ChatService(2);
    }

    @Test
    void sendMessage_whenValid_addsFormattedMessage() {
        chatService.sendMessage("Barista", "Your order is ready");

        assertEquals(1, chatService.messageCount());
        assertEquals("Barista: Your order is ready", chatService.getLastMessage());
    }

    @Test
    void sendMessage_whenOverCapacity_evictsOldestMessage() {
        chatService.sendMessage("A", "first");
        chatService.sendMessage("B", "second");
        chatService.sendMessage("C", "third");

        assertEquals(2, chatService.messageCount());
        assertIterableEquals(List.of("B: second", "C: third"), chatService.getMessages());
    }

    @Test
    void sendMessage_whenBlankInput_throws() {
        assertThrows(IllegalArgumentException.class, () -> chatService.sendMessage("", "hello"));
        assertThrows(IllegalArgumentException.class, () -> chatService.sendMessage("Barista", " "));
    }

    @Test
    void getLastMessage_whenEmpty_returnsNull() {
        assertNull(chatService.getLastMessage());
    }

    @Test
    void clear_removesAllMessages() {
        chatService.sendMessage("A", "first");
        chatService.sendMessage("B", "second");

        chatService.clear();

        assertEquals(0, chatService.messageCount());
        assertNull(chatService.getLastMessage());
    }
}
