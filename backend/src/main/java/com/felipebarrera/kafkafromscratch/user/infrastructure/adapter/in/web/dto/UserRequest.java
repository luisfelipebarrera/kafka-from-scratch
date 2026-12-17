package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.dto;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        UUID id,
        String firstName,
        String lastName,
        @JsonProperty("email") @NotBlank String email,
        String preferredModel) {
}
