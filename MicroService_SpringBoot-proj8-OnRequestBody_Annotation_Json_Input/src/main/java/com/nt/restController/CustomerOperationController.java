package com.nt.restController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Customer;

@RestController
@RequestMapping("/customer")
public class CustomerOperationController {

	@PostMapping("/save")
	public ResponseEntity<Customer> postMethodName(@RequestBody Customer entity) {
		//TODO: process POST request
		System.out.println("Customer Deatils::"+entity);
		
		return new ResponseEntity<Customer>(entity,HttpStatus.CREATED);
	}
	
}
