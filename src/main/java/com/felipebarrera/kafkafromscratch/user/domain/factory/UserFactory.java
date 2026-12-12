package com.felipebarrera.kafkafromscratch.user.domain.factory;

import java.util.UUID;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;

public class UserFactory {

    private UserFactory() {
        // Private constructor to prevent instantiation
    }

    public static User createUser(String name, String email) {
        return new User(
                UUID.randomUUID(),
                name,
                email);
    }

    public static User recreateUser(UUID id, String name, String email) {
        return new User(
                id,
                name,
                email);
    }

}
