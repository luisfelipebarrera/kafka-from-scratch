package com.felipebarrera.kafkafromscratch.common.infrastructure.event.producer;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.apache.avro.generic.GenericRecord;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<String, GenericRecord> kafkaTemplate;

    public Mono<SendResult<String, GenericRecord>> send(String topic, GenericRecord message) {
        log.info("Producing message to topic {}: {}", topic, message);

        return Mono.fromSupplier(() -> UUID.randomUUID().toString())
                .doOnNext(uuid -> log.info("Sending message to topic {} with key {}", topic, uuid))
                .flatMap(uuid -> Mono.fromFuture(kafkaTemplate.send(topic, uuid, message)))
                .doOnSuccess(sendResult -> {
                    log.info("Message produced to partition {} with offset {}",
                            sendResult.getRecordMetadata().partition(),
                            sendResult.getRecordMetadata().offset());
                }).doOnError(throwable -> {
                    log.error("Error producing message to topic {}: {}", topic,
                            throwable.getMessage(), throwable);
                });
    }

}
