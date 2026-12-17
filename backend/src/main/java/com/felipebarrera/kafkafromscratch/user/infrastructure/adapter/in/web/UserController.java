package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.dto.ApiResponse;
import com.felipebarrera.kafkafromscratch.user.application.port.in.GetUserByEmailUseCase;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.dto.UserResponse;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.mapper.UserMapper;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

        private final GetUserByEmailUseCase getUserByEmailUseCase;
        private final UserMapper userMapper;

        @GetMapping("by-email")
        public Mono<ResponseEntity<ApiResponse<UserResponse>>> getUserByEmail(@RequestParam String email) {

                return getUserByEmailUseCase.execute(email)
                                .map(userResult -> userMapper.toResponse(userResult))
                                .map(dto -> ResponseEntity.ok(ApiResponse.ok(dto)))
                                .defaultIfEmpty(
                                                ResponseEntity.status(HttpStatus.NOT_FOUND)
                                                                .body(new ApiResponse<>(404, "User not found",
                                                                                "Proceed to registration", null,
                                                                                null)));
        }
}
