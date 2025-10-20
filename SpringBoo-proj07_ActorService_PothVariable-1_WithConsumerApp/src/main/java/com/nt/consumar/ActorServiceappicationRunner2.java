package com.nt.consumar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class ActorServiceappicationRunner2 implements CommandLineRunner {

	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("........................");
		String baseurl = "http://localhost:8888/all/wish";
		ResponseEntity<String> response = template.getForEntity(baseurl, String.class);

		System.out.println("Result:" + response);

	}

}
