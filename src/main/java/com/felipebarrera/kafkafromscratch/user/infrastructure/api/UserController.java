package com.felipebarrera.kafkafromscratch.user.infrastructure.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

}

// Video 6

/*
 * @RestController
 * 
 * @RequestMapping("/api/events")
 * 
 * @RequiredArgsConstructor
 * public class EventController {
 * 
 * private final ReactiveKafkaProducer producer;
 * 
 * @PostMapping
 * public Mono<ResponseEntity<String>> publishEvent(@RequestBody GenericRecord
 * payload) {
 * return producer.send("mi-topico-avro", payload)
 * // Transformamos el SendResult en una respuesta HTTP 202 Accepted
 * .map(result -> ResponseEntity.accepted()
 * .body("Evento publicado en offset: " + result.getRecordMetadata().offset()))
 * // Si Kafka falla, capturamos el error reactivamente y devolvemos un 500
 * .onErrorResume(error -> Mono.just(
 * ResponseEntity.internalServerError().body("Error publicando evento")
 * ));
 * }
 * }
 */