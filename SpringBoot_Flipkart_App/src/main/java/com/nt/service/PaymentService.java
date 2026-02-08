package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
	@Autowired
	private KafkaTemplate<String, String> kafkaTemplate;

	@KafkaListener(topics = "order_created", groupId = "payment-group")
	public void processpament(String orderId) {
		System.out.println("pament started for oder" + orderId);
		kafkaTemplate.send("payment_done", orderId);
		System.out.println("payment done event published:" + orderId);
	}

}
