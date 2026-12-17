package com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.dto;

public record Pagination(
        int currentPage,
        int pageSize,
        long totalElements,
        int totalPages) {

}
