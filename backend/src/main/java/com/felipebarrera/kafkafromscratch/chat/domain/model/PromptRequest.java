package com.felipebarrera.kafkafromscratch.chat.domain.model;

import java.time.Instant;
import java.util.UUID;

public record PromptRequest(
    UUID requestId,
    UUID conversationId,
    String prompt,
    String model,
    Instant createdAt
) {}