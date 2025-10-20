package com.nt.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedBusUserOperationsController {

	@GetMapping("/Home")
	public String showHomePage() {
		return "<h1>WElcome to RedBus.com. in india<h1>";
	}

	@GetMapping("/after")
	public String afterLoginapge() {
		return "<h1>page After Login Activity</h1>";
	}
	@GetMapping("/user")
	public Authentication showUserDetails() {
		Authentication oauth=SecurityContextHolder.getContext().getAuthentication();
		return oauth;
	}

}
