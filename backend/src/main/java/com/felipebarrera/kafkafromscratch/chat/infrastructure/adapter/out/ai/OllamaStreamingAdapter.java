package com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.out.ai;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaChatOptions;
import org.springframework.stereotype.Component;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmStreamingPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@Component
@RequiredArgsConstructor
public class OllamaStreamingAdapter implements LlmStreamingPort {

    private final OllamaChatModel ollamaChatModel;

    @Override
    public Flux<String> streamResponse(String prompt, AiModel model) {
        var options = new OllamaChatOptions.Builder()
                .model(model.name())
                .build();

        return ollamaChatModel.stream(new Prompt(prompt, options))
                .map(chatResponse -> chatResponse.getResult().getOutput().getText())
                .filter(text -> text != null && !text.isEmpty());
    }

}
