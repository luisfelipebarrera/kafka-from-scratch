package com.felipebarrera.kafkafromscratch.user.infrastructure.event;

import java.util.List;
import java.util.function.Consumer;

import org.apache.avro.generic.GenericRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class UserKafkaEventConsumer implements Consumer<Message<GenericRecord>> {

    private final List<String> eventTypes;

    public UserKafkaEventConsumer(@Value("${app.kafka.event-types}") List<String> eventTypes) {
        this.eventTypes = eventTypes;
    }

    @KafkaListener(topics = "${app.kafka.topics.user-event}", groupId = "${app.kafka.kafka-from-scratch-group}", containerFactory = "kafkaListenerContainerFactory")
    @Override
    public void accept(Message<GenericRecord> message) {

        log.info("Received message: {}", message.getPayload());
        GenericRecord payload = message.getPayload();

        if (payload == null || payload.get("eventType") == null) {
            log.warn("Received message with null payload or eventType: {}", message);
            return;
        }

        String eventType = payload.get("eventType").toString();

        if (!eventTypes.contains(eventType)) {
            log.warn("Received message with unknown eventType: {}", eventType);
            return;
        }

        switch (eventType) {
            case "USER_CREATED" -> {
                log.info("Processing UserCreatedEvent: {}", payload);
                // Handle UserCreatedEvent
                // procesarUsuarioCreado(payload, message.getHeaders()
            }
            case "USER_VALIDATED" -> {
                log.info("Processing UserValidationEvent: {}", payload);
                // Handle UserValidationEvent
                // procesarUsuarioVValidado(payload, message.getHeaders())
            }
            default -> {
                log.warn("Unknown event type: {}", eventType);
            }
        }
    }

    /*
     * private void procesarUsuarioCreado(GenericRecord payload, MessageHeaders
     * headers) {
     * String id = Objects.toString(payload.get("id"), null);
     * // Lógica de negocio...
     * }
     * 
     * private void procesarUsuarioActualizado(GenericRecord payload, MessageHeaders
     * headers) {
     * // Lógica de negocio...
     * }
     */

}
