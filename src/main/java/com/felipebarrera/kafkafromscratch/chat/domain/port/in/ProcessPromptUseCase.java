package com.felipebarrera.kafkafromscratch.chat.domain.port.in;

import com.felipebarrera.kafkafromscratch.chat.domain.model.PromptRequest;

import reactor.core.publisher.Mono;

public interface ProcessPromptUseCase {

    Mono<Void> process(PromptRequest request);
}
