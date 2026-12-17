package com.felipebarrera.kafkafromscratch.user.domain.model;

import java.util.UUID;

public record User(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String defaulAiModel) {

    public User {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be null or blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be null or blank");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank");
        }
    }
}
