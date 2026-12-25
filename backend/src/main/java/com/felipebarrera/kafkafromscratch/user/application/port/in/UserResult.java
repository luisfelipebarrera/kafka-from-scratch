package com.felipebarrera.kafkafromscratch.user.application.port.in;

import java.util.UUID;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;

public record UserResult(
        UUID id,
        String firstName,
        String lastName,
        String email,
        String defaulAiModel) {

    public static UserResult fromDomain(User user) {
        return new UserResult(
                user.id(),
                user.firstName(),
                user.lastName(),
                user.email(),
                user.defaulAiModel());
    }
}
