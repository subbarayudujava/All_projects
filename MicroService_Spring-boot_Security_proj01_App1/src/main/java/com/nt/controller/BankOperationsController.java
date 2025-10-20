package com.nt.controller;

import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankOperationsController {

	@GetMapping("/")
	public String showHomepage() {
		return "home";
	}

	@GetMapping("/offers")
	public String showOffers() {
		return "show_offers";
	}

	@GetMapping("/balance")
	public String showBalance(Map<String, Object> map) { // how to pass data by using map
		map.put("account_balance", new Random().nextInt(10000000));
		return "show_balance";
	}

	@GetMapping("/loan")
	public String approveloan(Map<String, Object> map) {
		map.put("loan_amount", new Random().nextInt(10000000));
		return "loan_Approve";
	}

	@GetMapping("/denide")
	public String showDenide() {
		return "authorization_Failure";
	}
}
