package com.felipebarrera.kafkafromscratch.user.infrastructure.config;

import org.mapstruct.factory.Mappers;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

import com.felipebarrera.kafkafromscratch.user.application.port.in.GetUserByEmailUseCase;
import com.felipebarrera.kafkafromscratch.user.application.port.out.UserRepositoryPort;
import com.felipebarrera.kafkafromscratch.user.application.service.GetUSerByEmailService;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.UserController;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.mapper.UserMapper;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.mongo.UserMongoAdapter;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.repository.UserRepository;

@Configuration
@EnableReactiveMongoRepositories(basePackageClasses = UserRepository.class)

public class UserBeanConfig {

    @Bean
    public UserRepositoryPort userRepositoryPort(UserRepository userRepository) {
        return new UserMongoAdapter(userRepository);
    }

    @Bean
    public GetUserByEmailUseCase getUserByEmailUseCase(UserRepositoryPort userRepositoryPort) {
        return new GetUSerByEmailService(userRepositoryPort);
    }

    @Bean
    public UserMapper userMapper() {
        return Mappers.getMapper(UserMapper.class);
    }

    @Bean
    public UserController userController(GetUserByEmailUseCase getUserByEmailUseCase, UserMapper userMapper) {
        return new UserController(getUserByEmailUseCase, userMapper);
    }
}
