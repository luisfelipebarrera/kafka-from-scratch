package com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        int responseCode,
        String responseMessage,
        String responseDetail,
        T data,
        Metadata metadata) {
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, null, null, data, null);
    }

    public static <T> ApiResponse<T> ok(String message, T data, Metadata metadata) {
        return new ApiResponse<>(200, message, null, data, metadata);
    }
}
