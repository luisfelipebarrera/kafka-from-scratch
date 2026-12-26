package com.felipebarrera.kafkafromscratch.chat.infrastructure.config;

import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.in.web.ModelRestController;
import com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.out.ai.ClaudeModelCatalogAdapter;
import com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.out.ai.OllamaModelCatalogAdapter;

@Configuration
// @EnableReactiveMongoRepositories(basePackageClasses = UserRepository.class)
public class ChatBeanConfig {

    @Bean
    @ConditionalOnProperty(name = "app.llm.provider", havingValue = "ollama", matchIfMissing = true)
    public LlmModelCatalogPort llmModelCatalogPort(OllamaApi ollamaApi) {
        return new OllamaModelCatalogAdapter(ollamaApi);
    }

    @Bean
    @ConditionalOnProperty(name = "app.llm.provider", havingValue = "claude")
    public LlmModelCatalogPort claudeModelCatalogPort(/* AnthropicApi anthropicApi */) {
        return new ClaudeModelCatalogAdapter(/* anthropicApi */);
    }

    @Bean
    public ModelRestController modelRestController(LlmModelCatalogPort modelCatalog) {
        return new ModelRestController(modelCatalog);
    }
}
