package com.nt.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Customer;

@RestController
@RequestMapping("/all")
public class Controller {
	
     @GetMapping("/show")
     public ResponseEntity<Customer>  showCustomerData(){
    	 Customer customer =new Customer(1001,"Subbarayudu","Bangalore",808.90);
    	 return new ResponseEntity<>(customer,HttpStatus.OK);
    	 }
}
