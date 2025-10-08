package com.example.ragchat.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@Table(name = "chat_messages",
        indexes = {@Index(name = "idx_session_created", columnList = "sessionId, createdAt")})
public class ChatMessage {

    @Id
    @Column(nullable = false, updatable = false)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String sessionId;

    @Column(nullable = false)
    private String sender;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(columnDefinition = "TEXT")
    private String contextJson;

    private Instant createdAt = Instant.now();

    public ChatMessage(String sessionId, String sender, String content, String contextJson) {
        this.sessionId = sessionId;
        this.sender = sender;
        this.content = content;
        this.contextJson = contextJson;
    }

    public ChatMessage() {

    }
}
