package com.nt.rest;

import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netflix.hystrix.contrib.javanica.annotation.HystrixCommand;

@RestController
@RequestMapping("/ticket")
public class TicketBookingIOperationContloller {

	@GetMapping("/booking")
	@HystrixCommand(fallbackMethod = "dummyMethod")
	public ResponseEntity<String> bookTickets() {
		System.out.println("TicketBookingIOperationContloller.bookTicket");
		if (new Random().nextInt(10) < 5)
			throw new RuntimeException("problem in ticket booking");

		return new ResponseEntity<String>("Ticket Booked.....", HttpStatus.OK);
	}

	public ResponseEntity<String> dummyMethod() {
       System.out.println("TicketBookingIOperationContloller.dummyMethod()");
		return new ResponseEntity<String>("Booking ststus is failure......", HttpStatus.OK);
	}
}
