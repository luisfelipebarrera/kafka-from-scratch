package com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.out.ai;

import java.util.List;

import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.stereotype.Component;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ClaudeModelCatalogAdapter implements LlmModelCatalogPort {
    @Override

    // private final AnthropicApi anthropicApi;

    public List<AiModel> getAvailableModels() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAvailableModels'");
    }
}
