package com.example.ragchat.dto;

import jakarta.validation.constraints.NotBlank;

public record RenameSessionRequest(
        @NotBlank String title) {}
