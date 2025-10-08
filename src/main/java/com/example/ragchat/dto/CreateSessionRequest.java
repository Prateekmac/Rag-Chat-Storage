package com.example.ragchat.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateSessionRequest(
        @NotBlank String userId,
        @NotBlank String title) {}
