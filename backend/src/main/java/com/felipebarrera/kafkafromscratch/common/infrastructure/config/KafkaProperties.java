package com.felipebarrera.kafkafromscratch.common.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;

@Validated
@ConfigurationProperties(prefix = "app.kafka")
public record KafkaProperties(
                @NotBlank(message = "Bootstrap servers must not be blank") String bootstrapServers,
                @NotBlank(message = "Group ID must not be blank") String groupId,
                @NotBlank(message = "Schema registry URL must not be blank") String schemaRegistryUrl,
                @NotBlank(message = "Topics must not be blank") Topics topics) {

        public record Topics(
                        @NotBlank(message = "User events topic must not be blank") String userEvents,
                        @NotBlank(message = "User validation event topic must not be blank") String userValidationEvent) {
        }
}
