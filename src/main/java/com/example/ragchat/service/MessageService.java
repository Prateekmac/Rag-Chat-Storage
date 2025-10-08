package com.example.ragchat.service;

import com.example.ragchat.entity.ChatMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MessageService {
    public ChatMessage addMessage(String sessionId, String sender, String content, String contextJson);
    public Page<ChatMessage> getMessages(String sessionId, Pageable pageable);
    public void deleteMessagesForSession(String sessionId);
}
