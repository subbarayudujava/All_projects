package com.mk.ms;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billing")
public class BillingService {
 
	@GetMapping("/details")
	public ResponseEntity<String> billingDetails()
	{
		return new ResponseEntity<String>("Only Cards and UPI Payments are Acceptable",HttpStatus.OK);
	}//method
	
}//class