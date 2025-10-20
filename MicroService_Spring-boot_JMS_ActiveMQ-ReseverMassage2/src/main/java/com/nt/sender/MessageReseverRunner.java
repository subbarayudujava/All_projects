package com.nt.sender;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class MessageReseverRunner {
	
   @JmsListener(destination = "mq1")
	public void showMessage(String text) {
		System.out.println("Sender as send the message:"+text);
	}
}
