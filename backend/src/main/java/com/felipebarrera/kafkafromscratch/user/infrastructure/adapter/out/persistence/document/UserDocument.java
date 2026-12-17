package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.document;

import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;

@Document(collection = "users")
public record UserDocument(
                @Id String id,
                @Indexed(unique = true) String email,
                String firstName,
                String lastName,
                String defaultAiModel) {

        public User toDomain() {
                UUID uuid = UUID.fromString(id);
                return new User(uuid, firstName, lastName, email, defaultAiModel);
        }
}