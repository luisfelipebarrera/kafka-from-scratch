package com.felipebarrera.kafkafromscratch.chat.application.service;

import java.time.Instant;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.felipebarrera.kafkafromscratch.chat.application.port.in.ProcessPromptUseCase;
import com.felipebarrera.kafkafromscratch.chat.application.port.out.ChatEventPublisherPort;
import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmStreamingPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;
import com.felipebarrera.kafkafromscratch.chat.domain.model.GeneratedToken;
import com.felipebarrera.kafkafromscratch.chat.domain.model.PromptRequest;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProcessPromptService implements ProcessPromptUseCase {

    private final LlmModelCatalogPort modelCatalog;
    private final LlmStreamingPort llmStreaming;
    private final ChatEventPublisherPort eventPublisher;

    @Override
    public Mono<Void> process(PromptRequest request) {

        AtomicInteger sequence = new AtomicInteger(0);

        AiModel selectedModel = modelCatalog.getAvailableModels().stream()
                .filter(model -> model.name().equals(request.model()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Model not found: " + request.model()));

        return llmStreaming.streamResponse(request.prompt(), selectedModel)
                .map(chunk -> new GeneratedToken(
                        request.requestId(),
                        request.conversationId(),
                        chunk,
                        sequence.incrementAndGet(),
                        false,
                        Instant.now()))
                .flatMap(eventPublisher::publishTokenGenerated)
                .then(Mono.defer(() -> eventPublisher.publishTokenGenerated(new GeneratedToken(
                        request.requestId(),
                        request.conversationId(),
                        "",
                        sequence.incrementAndGet(),
                        true,
                        Instant.now()))));
    }

}
