package com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.kafka;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Validated
@ConfigurationProperties(prefix = "app.kafka")
public record KafkaProperties(
                @NotBlank(message = "Bootstrap servers must not be blank") String bootstrapServers,
                @NotBlank(message = "Group ID must not be blank") String groupId,
                @NotBlank(message = "Schema registry URL must not be blank") String schemaRegistryUrl,
                @NotNull(message = "Topics must not be null") @Valid Topics topics,
                @NotEmpty(message = "Event types must not be empty") List<String> eventTypes) {

        public record Topics(
                        @NotBlank(message = "User topic must not be blank") String user) {
        }
}
