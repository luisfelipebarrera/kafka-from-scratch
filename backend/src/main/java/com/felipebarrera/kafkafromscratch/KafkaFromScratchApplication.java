package com.felipebarrera.kafkafromscratch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Import;

import com.felipebarrera.kafkafromscratch.chat.infrastructure.config.ChatBeanConfig;
import com.felipebarrera.kafkafromscratch.common.infrastructure.config.CommonConfig;
import com.felipebarrera.kafkafromscratch.user.infrastructure.config.UserBeanConfig;

@SpringBootConfiguration
@EnableAutoConfiguration
@ConfigurationPropertiesScan
@Import({
		CommonConfig.class,
		ChatBeanConfig.class,
		UserBeanConfig.class
})
public class KafkaFromScratchApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaFromScratchApplication.class, args);
	}

}
