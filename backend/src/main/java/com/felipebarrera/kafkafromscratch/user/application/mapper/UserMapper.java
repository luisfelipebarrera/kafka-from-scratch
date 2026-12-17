package com.felipebarrera.kafkafromscratch.user.application.mapper;

import org.mapstruct.Mapper;

import com.felipebarrera.kafkafromscratch.user.application.port.in.UserResult;
import com.felipebarrera.kafkafromscratch.user.domain.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResult toResult(User user);
}
