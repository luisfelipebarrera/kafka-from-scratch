package com.felipebarrera.kafkafromscratch.user.application.port.in;

import reactor.core.publisher.Mono;

public interface GetUserByEmailUseCase {

    Mono<UserResult> execute(String email);
}
