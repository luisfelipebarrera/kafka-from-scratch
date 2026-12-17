package com.felipebarrera.kafkafromscratch.chat.application.port.out;

import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import reactor.core.publisher.Flux;

public interface LlmStreamingPort {
    Flux<String> streamResponse(String prompt, AiModel model);
}
