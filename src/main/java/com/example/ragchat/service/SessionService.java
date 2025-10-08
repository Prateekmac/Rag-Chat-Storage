package com.example.ragchat.service;

import com.example.ragchat.entity.ChatSession;

import java.util.List;

public interface SessionService {

    public ChatSession createSession(String userId, String title);
    public ChatSession getSessionById(String id);
    public ChatSession renameSession(String id, String title);
    public void setFavorite(String id, boolean fav);
    public void deleteSessionById(String sessionId);
    public List<ChatSession> listSessionsForUser(String userId);

}
