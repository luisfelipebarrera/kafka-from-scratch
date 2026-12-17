package com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.in.web;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/models")
@RequiredArgsConstructor
public class ModelRestController {

    // The LlmModelCatalogPort is injected directly to provide access to the model catalog; 
    // this design is justified by CQRS, given that this controller is responsible solely for reading data, 
    // not for modifying it.
    private final LlmModelCatalogPort modelCatalog;

    @GetMapping
    public List<String> getAvailableModels() {
        return modelCatalog.getAvailableModels().stream().map(model -> model.name()).toList();
    }

}
