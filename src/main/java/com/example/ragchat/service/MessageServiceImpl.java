package com.example.ragchat.service;

import com.example.ragchat.entity.ChatMessage;
import com.example.ragchat.entity.ChatSession;
import com.example.ragchat.exception.NotFoundException;
import com.example.ragchat.repository.ChatMessageRepository;
import com.example.ragchat.repository.ChatSessionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageServiceImpl implements MessageService {
    private final ChatMessageRepository messageRepository;
    private final ChatSessionRepository sessionRepository;

    public MessageServiceImpl(ChatMessageRepository messageRepository, ChatSessionRepository sessionRepository) {
        this.messageRepository = messageRepository;
        this.sessionRepository = sessionRepository;
    }

    @Override
    public ChatMessage addMessage(String sessionId, String sender, String content, String contextJson) {
        log.info("addMessage method execution started");
        // validate session exists
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new NotFoundException("Session not found"));
        ChatMessage m = new ChatMessage(sessionId, sender, content, contextJson);
        session.setUpdatedAt(java.time.Instant.now());
        sessionRepository.save(session);
        return messageRepository.save(m);
    }

    @Override
    public Page<ChatMessage> getMessages(String sessionId, Pageable pageable) {
        // validate session exists
        if (!sessionRepository.existsById(sessionId)) {
            throw new NotFoundException("Session not found");
        }
        return messageRepository.findBySessionIdOrderByCreatedAtAsc(sessionId, pageable);
    }

    @Override
    public void deleteMessagesForSession(String sessionId) {
        messageRepository.deleteBySessionId(sessionId);
    }
}
