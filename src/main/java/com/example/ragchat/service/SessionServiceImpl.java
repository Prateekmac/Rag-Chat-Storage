package com.example.ragchat.service;

import com.example.ragchat.entity.ChatSession;
import com.example.ragchat.exception.NotFoundException;
import com.example.ragchat.repository.ChatSessionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Slf4j
public class SessionServiceImpl implements SessionService {
    private final ChatSessionRepository sessionRepository;

    public SessionServiceImpl(ChatSessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    @Override
    public ChatSession createSession(String userId, String title) {
        ChatSession s = new ChatSession(userId, title);
        return sessionRepository.save(s);
    }

    @Override
    public ChatSession getSessionById(String id) {
        return sessionRepository.findById(id).orElseThrow(() -> new NotFoundException("Session not found"));
    }

    @Override
    @Transactional
    public ChatSession renameSession(String id, String title) {
        log.info("renameSession execution started");
        ChatSession s = getSessionById(id);
        s.setTitle(title);
        s.setUpdatedAt(Instant.now());
        return sessionRepository.save(s);
    }

    @Override
    @Transactional
    public void setFavorite(String id, boolean fav) {
        ChatSession s = getSessionById(id);
        s.setFavorite(fav);
        s.setUpdatedAt(Instant.now());
        sessionRepository.save(s);
    }

    @Override
    @Transactional
    public void deleteSessionById(String sessionId) {
        sessionRepository.deleteById(sessionId);
    }

    @Override
    public List<ChatSession> listSessionsForUser(String userId) {
        return sessionRepository.findByUserIdOrderByUpdatedAtDesc(userId);
    }
}
