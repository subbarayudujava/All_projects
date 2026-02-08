package com.nt.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class notificationservice {
	@KafkaListener(topics = "payment_done", groupId = "notification-group")
	public void sendNotification(String orderId) {
    System.out.println("notification send your order:"+orderId);
	}

}
