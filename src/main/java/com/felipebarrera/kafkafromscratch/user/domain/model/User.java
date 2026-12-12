package com.felipebarrera.kafkafromscratch.user.domain.model;

import java.util.UUID;

public record User(UUID id, String name, String email) {

    public User {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank");
        }
    }
}
