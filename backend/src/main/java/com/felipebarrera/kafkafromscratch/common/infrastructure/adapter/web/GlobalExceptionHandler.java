package com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.web;

import java.net.URI;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(WebExchangeBindException.class)
        public Mono<ResponseEntity<ProblemDetail>> handleValidationErrors(
                        WebExchangeBindException ex, ServerWebExchange exchange) {

                log.error("Request contains invalid fields {}: {}", exchange.getRequest().getPath(),
                                ex.getMessage(), ex);

                Map<String, String> errors = new HashMap<>();
                ex.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

                ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                                HttpStatus.BAD_REQUEST, "The request contains invalid fields");
                problemDetail.setTitle("Error de validación");
                problemDetail.setInstance(URI.create(exchange.getRequest().getPath().value()));
                problemDetail.setProperty("timestamp", Instant.now());
                problemDetail.setProperty("errors", errors);

                return Mono.just(ResponseEntity.badRequest().body(problemDetail));
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public Mono<ResponseEntity<ProblemDetail>> handleIllegalArgument(
                        IllegalArgumentException ex, ServerWebExchange exchange) {

                ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
                problemDetail.setTitle("Petición incorrecta");
                problemDetail.setInstance(URI.create(exchange.getRequest().getPath().value()));
                problemDetail.setProperty("timestamp", Instant.now());

                return Mono.just(ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail));
        }

        @ExceptionHandler(Exception.class)
        public Mono<ResponseEntity<ProblemDetail>> handleGenericException(
                        Exception ex, ServerWebExchange exchange) {

                log.error("Unexpected error processing the request {}: {}", exchange.getRequest().getPath(),
                                ex.getMessage(), ex);

                ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                                HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected internal error occurred");
                problemDetail.setTitle("Error interno del servidor");
                problemDetail.setInstance(URI.create(exchange.getRequest().getPath().value()));
                problemDetail.setProperty("timestamp", Instant.now());

                return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetail));
        }
}
