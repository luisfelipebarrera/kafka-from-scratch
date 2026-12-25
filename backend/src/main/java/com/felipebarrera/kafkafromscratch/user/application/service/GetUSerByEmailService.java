package com.felipebarrera.kafkafromscratch.user.application.service;

import com.felipebarrera.kafkafromscratch.user.application.port.in.GetUserByEmailUseCase;
import com.felipebarrera.kafkafromscratch.user.application.port.in.UserResult;
import com.felipebarrera.kafkafromscratch.user.application.port.out.UserRepositoryPort;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetUSerByEmailService implements GetUserByEmailUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<UserResult> execute(String email) {
        return userRepositoryPort.findByEmail(email.trim().toLowerCase())
                .map(user -> UserResult.fromDomain(user));
    }

}
