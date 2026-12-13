package com.felipebarrera.kafkafromscratch.chat.domain.port.in;

import reactor.core.publisher.Mono;

public interface SendPromptUseCase {

    Mono<Void> sendPrompt(String prompt, String model);
}
