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
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler(WebExchangeBindException.class)
        public Mono<ResponseEntity<ProblemDetail>> handleValidationErrors(
                        WebExchangeBindException ex, ServerWebExchange exchange) {

                Map<String, String> errors = new HashMap<>();
                ex.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

                ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                                HttpStatus.BAD_REQUEST, "La solicitud contiene campos inválidos");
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

                ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                                HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error interno inesperado");
                problemDetail.setTitle("Error interno del servidor");
                problemDetail.setInstance(URI.create(exchange.getRequest().getPath().value()));
                problemDetail.setProperty("timestamp", Instant.now());

                return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetail));
        }
}
