package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class SpringBooProj07ActorServicePothVariable1WithConsumerAppApplication {

	@Bean(name = "template")
	    public RestTemplate createTemplate() {
		return new RestTemplate();
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringBooProj07ActorServicePothVariable1WithConsumerAppApplication.class, args);
	}

}
