package com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.out.ai;

import java.util.Collections;
import java.util.List;

import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.stereotype.Component;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
@RequiredArgsConstructor
public class OllamaModelCatalogAdapter implements LlmModelCatalogPort {

    private final OllamaApi ollamaApi;

    @Override
    public Mono<List<AiModel>> getAvailableModels() {

        return Mono.fromCallable(() -> {
            var response = ollamaApi.listModels();

            if (response == null || response.models() == null) {
                return Collections.<AiModel>emptyList();
            }

            return response.models().stream()
                    .map(model -> new AiModel(model.name()))
                    .toList();
        }).subscribeOn(Schedulers.boundedElastic());
    }

}
