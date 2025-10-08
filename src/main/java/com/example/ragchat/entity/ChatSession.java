package com.example.ragchat.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;


@Entity
@Data
@Table(name = "chat_sessions")
public class ChatSession {

    @Id
    @Column(nullable = false, updatable = false)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String title;

    private boolean favorite = false;

    private Instant createdAt = Instant.now();

    private Instant updatedAt = Instant.now();

    public ChatSession(String userId, String title) {
        this.userId = userId;
        this.title = title;
    }

    public ChatSession() {

    }
}
