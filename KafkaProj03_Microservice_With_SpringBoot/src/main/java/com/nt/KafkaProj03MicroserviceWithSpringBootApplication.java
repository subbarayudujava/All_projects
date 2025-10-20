package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class KafkaProj03MicroserviceWithSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaProj03MicroserviceWithSpringBootApplication.class, args);
	}

}
