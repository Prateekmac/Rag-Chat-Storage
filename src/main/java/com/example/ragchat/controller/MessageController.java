package com.example.ragchat.controller;

import com.example.ragchat.dto.AddMessageRequest;
import com.example.ragchat.entity.ChatMessage;
import com.example.ragchat.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/messages")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping("/session/{sessionId}")
    public ResponseEntity<ChatMessage> addMessage(@PathVariable("sessionId") String sessionId, @Valid @RequestBody AddMessageRequest req) {
        ChatMessage m = messageService.addMessage(sessionId, req.sender(), req.content(), req.contextJson());
        return ResponseEntity.ok(m);
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<Page<ChatMessage>> getMessages(
            @PathVariable("sessionId") String sessionId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "50") int size) {
        return ResponseEntity.ok(messageService.getMessages(sessionId, PageRequest.of(page, size)));
    }
}
