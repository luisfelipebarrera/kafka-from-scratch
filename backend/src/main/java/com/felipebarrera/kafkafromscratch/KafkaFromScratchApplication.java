package com.felipebarrera.kafkafromscratch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class KafkaFromScratchApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaFromScratchApplication.class, args);
	}

}
