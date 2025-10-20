package com.nt.rest;

import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;
import com.netflix.hystrix.contrib.javanica.annotation.HystrixProperty;

@RestController
@RequestMapping("/ticket")
public class TicketBookingIOperationContloller {

	@GetMapping("/booking")
	/*@HystrixCommand(fallbackMethod = "dummyMethod",commandProperties=
	              {@HystrixProperty(name = "circuitBreaker.enabled", value = "true")})*/
	@HystrixCommand(fallbackMethod = "dummyMethod",commandProperties=
	              {@HystrixProperty(name = "circuitBreaker.enabled", value = "true"),
	              @HystrixProperty(name = "circuitBreaker.requestVolumeThreshold", value = "5"),
	              @HystrixProperty(name = "circuitBreaker.sleepWindowInMilliseconds", value = "70000")
	              
	              })
	
	public ResponseEntity<String> bookTickets() {
		System.out.println("TicketBookingIOperationContloller.bookTicket");
		if (new Random().nextInt(10) < 8)
			throw new RuntimeException("problem in ticket booking");	
		return new ResponseEntity<String>("Ticket Booked.....", HttpStatus.OK);
	}
      int count=0;
	public ResponseEntity<String> dummyMethod() {
       System.out.println("TicketBookingIOperationContloller.dummyMethod()"+ ++count);
		return new ResponseEntity<String>("Booking ststus is failure......", HttpStatus.OK);
	}
	
}
