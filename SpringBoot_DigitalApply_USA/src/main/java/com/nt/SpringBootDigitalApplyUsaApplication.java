package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootDigitalApplyUsaApplication {

	public static void main(String[] args) {
		SpringApplication app=new SpringApplication(SpringBootDigitalApplyUsaApplication.class);
		app.setWebApplicationType(WebApplicationType.NONE);
		app.run(args);
	}

}
