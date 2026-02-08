package com.nt.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void placeOrder(String orderId) {
        // Simulate placing order
        System.out.println("Order Created: " + orderId);
        kafkaTemplate.send("order_created", orderId);
        System.out.println("✅ Order Created Event Published to Kafka topic: order_created");
    }
}
