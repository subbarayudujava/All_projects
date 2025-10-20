package com.nt;

import java.util.Date;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SpringBootSchedulingProject2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootSchedulingProject2Application.class, args);
		System.out.println("app stared in:"+new Date());
	}

}
