package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actuator")
public class ActuatorDemoOperationsController {
    
	
	@GetMapping("/details")
	
	public ResponseEntity<String> showMeassge(){
		
		return new ResponseEntity<String>("Welcome to Actuator Demo",HttpStatus.OK);
	}
}
