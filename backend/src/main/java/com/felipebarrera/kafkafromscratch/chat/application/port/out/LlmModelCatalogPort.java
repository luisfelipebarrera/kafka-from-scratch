package com.felipebarrera.kafkafromscratch.chat.application.port.out;

import java.util.List;

import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

public interface LlmModelCatalogPort {

    List<AiModel> getAvailableModels();
}
