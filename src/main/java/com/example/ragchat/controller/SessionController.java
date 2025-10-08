package com.example.ragchat.controller;

import com.example.ragchat.dto.CreateSessionRequest;
import com.example.ragchat.dto.RenameSessionRequest;
import com.example.ragchat.entity.ChatSession;
import com.example.ragchat.service.MessageService;
import com.example.ragchat.service.SessionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sessions")
public class SessionController {

    @Autowired
    private SessionService sessionService;
    @Autowired
    private MessageService messageService;


    @PostMapping
    public ResponseEntity<ChatSession> create(@Valid @RequestBody CreateSessionRequest req) {
        ChatSession s = sessionService.createSession(req.userId(), req.title());
        return ResponseEntity.ok(s);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ChatSession>> listForUser(@PathVariable("userId") String userId) {
        return ResponseEntity.ok(sessionService.listSessionsForUser(userId));
    }

    @PatchMapping("/{sessionId}/rename")
    public ResponseEntity<ChatSession> rename(@PathVariable("sessionId") String sessionId, @Valid @RequestBody RenameSessionRequest req) {
        return ResponseEntity.ok(sessionService.renameSession(sessionId, req.title()));
    }

    @PostMapping("/{id}/favorite")
    public ResponseEntity<Void> setFavorite(@PathVariable("id") String id, @RequestParam("fav") boolean fav) {
        sessionService.setFavorite(id, fav);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<Void> delete(@PathVariable("sessionId") String sessionId) {
        messageService.deleteMessagesForSession(sessionId);
        sessionService.deleteSessionById(sessionId);
        return ResponseEntity.noContent().build();
    }
}
