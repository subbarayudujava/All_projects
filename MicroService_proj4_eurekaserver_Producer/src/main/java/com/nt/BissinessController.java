package com.nt;

import org.springframework.beans.factory.annotation.Value;

public class BissinessController {

	@Value("${server.port}")
	private int port;
	@Value("${eureka.instance.instance-id}")
	private String instanceId;
	
	
	
	

}
