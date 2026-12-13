package com.felipebarrera.kafkafromscratch.chat.domain.model;

public record AiModel(String name) {

    public AiModel {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Model name cannot be null or blank");
        }
    }
}
