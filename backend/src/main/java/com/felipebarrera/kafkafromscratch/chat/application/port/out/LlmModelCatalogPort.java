package com.felipebarrera.kafkafromscratch.chat.application.port.out;

import java.util.List;

import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import reactor.core.publisher.Mono;

public interface LlmModelCatalogPort {

    Mono<List<AiModel>> getAvailableModels();
}
