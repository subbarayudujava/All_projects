package com.nt.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class ActorServiceConsumerAppRunner2 implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
       System.out.println("........................");
       RestTemplate restTemplate=new RestTemplate();
       String baseurl="http://localhost:8888/all/wish";
       ResponseEntity<String> response=restTemplate.getForEntity(baseurl, String.class);
       
       System.out.println("Result:"+response);
       
	}

}
