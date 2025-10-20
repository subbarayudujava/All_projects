package com.nt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.hystrix.EnableHystrix;
import org.springframework.cloud.netflix.hystrix.dashboard.EnableHystrixDashboard;

@SpringBootApplication
@EnableHystrix
@EnableHystrixDashboard  //live screaming circuit open or not 
public class MicroServiceProj09FallBackMethodWithCircuteBrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroServiceProj09FallBackMethodWithCircuteBrackerApplication.class, args);
	}

}
