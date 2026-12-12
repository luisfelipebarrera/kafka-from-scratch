package com.felipebarrera.kafkafromscratch.user.application.service;

import com.felipebarrera.kafkafromscratch.user.domain.factory.UserFactory;
import com.felipebarrera.kafkafromscratch.user.domain.model.User;

import reactor.core.publisher.Mono;

public class UserCreatorService {

    public Mono<User> execute(String name, String email) {
        return Mono.fromCallable(() -> UserFactory.createUser(name, email));
    }
    
}
