package com.nt;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("jwt")
public class WishMeassage {

	@Autowired
	private LocalDateTime idt;

	public WishMeassage() {
		System.out.println("WishMeassage.WishMessageGnerate()");
	}

	public String showWishMeassageGenarate(String user) {
		int hour = idt.getHour();
		if (hour < 12) {
			return "Good Morning" + user;
		} else if (hour < 16) {
			return "good aftenoon" + user;
		}
		else if(hour<20) {
			return "Good Evening"+user;
		}else {
			return "Good Night"+user;
		}
	}

}
