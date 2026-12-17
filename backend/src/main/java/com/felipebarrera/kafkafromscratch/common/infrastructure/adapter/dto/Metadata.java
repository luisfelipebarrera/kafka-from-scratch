package com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.dto;

import java.time.Instant;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Metadata(
        Instant timestamp,
        String apiVersion,
        Pagination pagination,
        Map<String, Object> additionalInfo) {

    public static Metadata basic() {
        return new Metadata(Instant.now(), "v1", null, null);
    }

    public static Metadata withPagination(int page, int size, long totalElements) {
        int totalPages = size > 0 ? (int) Math.ceil((double) totalElements / size) : 0;
        Pagination pagination = new Pagination(page, size, totalElements, totalPages);
        return new Metadata(Instant.now(), "v1", pagination, null);
    }
}
