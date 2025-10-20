package com.nt.rest;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class WishMessageagenerate {
	
	@GetMapping("/all")
	public ResponseEntity<String> generateMeassage() {
		LocalDateTime idt = LocalDateTime.now();
		int hour = idt.getHour();
		String str = null;
		if (hour < 12) {
			str = "Good Morning";
		} else if (hour < 16) {
			str = "Good Aftenoon";
		} else if (hour < 20) {
			str = "good Evening";
		} else {
			str = "good Night";
		}
		return new ResponseEntity<String>(str, HttpStatus.OK);

	}
}
