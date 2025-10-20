package com.nt.client;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BillingServiceConsumer {
	
	@Autowired
	private DiscoveryClient client;
	
	public ResponseEntity<String> getBillingdetails(){
		List<ServiceInstance> listsi=client.getInstances("Billing-Service");
		ServiceInstance si=listsi.get(0);
		URI uri=si.getUri();
		String url=uri+"/billing/info";
		RestTemplate template=new RestTemplate();
		ResponseEntity<String> entity=template.getForEntity(uri, String.class);
		return entity;
		
	}

}
