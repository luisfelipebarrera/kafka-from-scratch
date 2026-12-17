package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.document.UserDocument;

import reactor.core.publisher.Mono;

public interface UserRepository extends ReactiveMongoRepository<UserDocument, String> {

    Mono<UserDocument> findByEmail(String email);
}
