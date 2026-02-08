package com.nt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.PaymentRequest;
import com.nt.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public String placeOrder(@RequestBody PaymentRequest request) {
        orderService.placeOrder(request.getOrderId());
        return "Order placed successfully for: " + request.getOrderId();
    }
}
