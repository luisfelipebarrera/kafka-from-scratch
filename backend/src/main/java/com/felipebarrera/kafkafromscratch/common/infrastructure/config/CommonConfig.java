package com.felipebarrera.kafkafromscratch.common.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.web.CorsFilterConfig;
import com.felipebarrera.kafkafromscratch.common.infrastructure.adapter.web.GlobalExceptionHandler;

@Configuration
@Import({
        CorsFilterConfig.class,
        GlobalExceptionHandler.class
})
public class CommonConfig {

}
