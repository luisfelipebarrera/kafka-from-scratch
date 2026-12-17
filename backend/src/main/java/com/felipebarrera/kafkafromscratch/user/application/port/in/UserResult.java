package com.felipebarrera.kafkafromscratch.user.application.port.in;

import java.util.UUID;

public record UserResult(
                UUID id,
                String firstName,
                String lastName,
                String email,
                String defaulAiModel) {
}
