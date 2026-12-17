package com.felipebarrera.kafkafromscratch.chat.application.port.out;

import com.felipebarrera.kafkafromscratch.chat.domain.model.GeneratedToken;
import com.felipebarrera.kafkafromscratch.chat.domain.model.PromptRequest;

import reactor.core.publisher.Mono;

public interface ChatEventPublisherPort {

    Mono<Void> publishPromptRequested(PromptRequest request);

    Mono<Void> publishTokenGenerated(GeneratedToken token);
}