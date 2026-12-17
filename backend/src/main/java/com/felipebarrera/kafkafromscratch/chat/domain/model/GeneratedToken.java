package com.felipebarrera.kafkafromscratch.chat.domain.model;

import java.time.Instant;
import java.util.UUID;

public record GeneratedToken(
        UUID requestId,
        UUID conversationId,
        String token,
        int sequence,
        boolean isLast,
        Instant timestamp) {
}
