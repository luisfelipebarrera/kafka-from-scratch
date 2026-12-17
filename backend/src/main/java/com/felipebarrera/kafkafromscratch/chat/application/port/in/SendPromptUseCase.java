package com.felipebarrera.kafkafromscratch.chat.application.port.in;

import reactor.core.publisher.Mono;

public interface SendPromptUseCase {

    Mono<Void> sendPrompt(String prompt, String model);
}
