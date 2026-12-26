package com.felipebarrera.kafkafromscratch.chat.infrastructure.adapter.in.web;

import java.util.Collections;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.felipebarrera.kafkafromscratch.chat.application.port.out.LlmModelCatalogPort;
import com.felipebarrera.kafkafromscratch.chat.domain.model.AiModel;
import com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.dto.ApiResponse;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/models")
@RequiredArgsConstructor
public class ModelRestController {

    // The LlmModelCatalogPort is injected directly to provide access to the model
    // catalog;
    // this design is justified by CQRS, given that this controller is responsible
    // solely for reading data,
    // not for modifying it.
    private final LlmModelCatalogPort modelCatalog;

    @GetMapping
    public Mono<ResponseEntity<ApiResponse<List<String>>>> getAvailableModels() {
        return modelCatalog.getAvailableModels()
                .map(models -> models.stream().map(AiModel::name).toList())
                .map(modelNames -> ResponseEntity.ok(ApiResponse.ok(modelNames)))
                .defaultIfEmpty(ResponseEntity.ok(ApiResponse.ok(Collections.emptyList())));
    }

}
