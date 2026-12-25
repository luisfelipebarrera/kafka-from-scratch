package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.mongo;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;
import com.felipebarrera.kafkafromscratch.user.application.port.out.UserRepositoryPort;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UserMongoAdapter implements UserRepositoryPort {

    private final UserRepository userRepository;

    @Override
    public Mono<User> findByEmail(String email) {

        return userRepository.findByEmail(email)
                .map(document -> document.toDomain());
    }

}
