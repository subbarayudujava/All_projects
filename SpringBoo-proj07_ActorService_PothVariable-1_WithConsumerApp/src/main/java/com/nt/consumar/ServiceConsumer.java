package com.nt.consumar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class ServiceConsumer implements CommandLineRunner {
	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
       String url="http://localhost:8888/all/wish ";
       ResponseEntity<String> reponse=template.getForEntity(url,String.class,1001,"Subbarayudu");
       System.out.println("Respone Body:"+reponse.getBody());
       System.out.println("Respone ststus:"+reponse.getStatusCode());
	}

}
