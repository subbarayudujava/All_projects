package com.nt.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContollerOfSecority {

	@GetMapping("/msg")
	public String getData() {
		return "Good morning";
	}

	@GetMapping("/welcome")
	public String getWelcome() {
		return "Welcome to Naresh IT from Hyderabad";
	}
	@GetMapping("/contract")
	public String getContract() {
		System.out.println("If you want forthoer details.....please contract these number");
		return "+91 6181424454";
	}
}
