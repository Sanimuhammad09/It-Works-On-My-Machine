package com.coffeeshop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * In-memory chat between staff and customers (demo implementation).
 */
public class ChatService {

    private final List<String> messages = new ArrayList<>();
    private final int maxMessages;

    public ChatService() {
        this(500);
    }

    public ChatService(int maxMessages) {
        if (maxMessages <= 0) {
            throw new IllegalArgumentException("maxMessages must be positive");
        }
        this.maxMessages = maxMessages;
    }

    public void sendMessage(String sender, String text) {
        Objects.requireNonNull(sender, "sender");
        Objects.requireNonNull(text, "text");
        if (sender.isBlank()) {
            throw new IllegalArgumentException("sender must not be blank");
        }
        if (text.isBlank()) {
            throw new IllegalArgumentException("text must not be blank");
        }
        String line = sender + ": " + text;
        messages.add(line);
        while (messages.size() > maxMessages) {
            messages.remove(0);
        }
    }

    public List<String> getMessages() {
        return Collections.unmodifiableList(new ArrayList<>(messages));
    }

    public String getLastMessage() {
        if (messages.isEmpty()) {
            return null;
        }
        return messages.get(messages.size() - 1);
    }

    public void clear() {
        messages.clear();
    }

    public int messageCount() {
        return messages.size();
    }
}
