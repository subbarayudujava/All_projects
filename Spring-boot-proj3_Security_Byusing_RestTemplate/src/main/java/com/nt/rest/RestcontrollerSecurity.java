package com.nt.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestcontrollerSecurity {
    
	
	@GetMapping("/welcome")
	public String getWelcome() {
		return "Welcome to Naresh IT from Hyderabad";
	}
}
