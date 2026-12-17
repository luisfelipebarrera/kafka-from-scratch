package com.felipebarrera.kafkafromscratch.user.application.service;

import org.springframework.stereotype.Service;

import com.felipebarrera.kafkafromscratch.user.application.port.in.GetUserByEmailUseCase;
import com.felipebarrera.kafkafromscratch.user.application.port.in.UserResult;
import com.felipebarrera.kafkafromscratch.user.application.port.out.UserRepositoryPort;
import com.felipebarrera.kafkafromscratch.user.application.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class GetUSerByEmailService implements GetUserByEmailUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final UserMapper userMapper;

    @Override
    public Mono<UserResult> execute(String email) {
        return userRepositoryPort.findByEmail(email.trim().toLowerCase())
                .map(user -> userMapper.toResult(user));
    }

}
