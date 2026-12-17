package com.felipebarrera.kafkafromscratch.user.application.port.out;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;

import reactor.core.publisher.Mono;

public interface UserRepositoryPort {

    Mono<User> findByEmail(String email);
}
