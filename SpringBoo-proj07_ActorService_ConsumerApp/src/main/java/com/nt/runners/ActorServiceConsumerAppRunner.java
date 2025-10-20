package com.nt.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ActorServiceConsumerAppRunner implements CommandLineRunner {

	@Override
	public void run(String... args) throws Exception {
		// create Template object
		RestTemplate rest = new RestTemplate();
		// prepar Base url
		String baseUrl = "http://localhost:8888/all/wish";
		// Invoke the Service/operation Url
		ResponseEntity<String> respone = rest.getForEntity(baseUrl, String.class);
		System.out.println("response status code:" + respone.getBody());
		System.out.println("Response header:" + respone.getStatusCode());

	}

}
