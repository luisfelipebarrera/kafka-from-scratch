
package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.mapper;

import org.mapstruct.Mapper;
import com.felipebarrera.kafkafromscratch.user.application.port.in.UserResult;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.in.web.dto.UserResponse;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(UserResult user);
}