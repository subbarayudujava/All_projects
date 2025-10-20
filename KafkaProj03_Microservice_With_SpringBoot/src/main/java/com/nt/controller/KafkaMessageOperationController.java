package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nt.consumer.MessageStore;
import com.nt.producer_sender.MessageProducer;

@RestController
public class KafkaMessageOperationController {

	@Autowired
	private MessageStore store;

	@Autowired
	private MessageProducer producer;

	@GetMapping("/send")
	public ResponseEntity<String> sendMessage(@RequestParam("message") String message) {
		String result = producer.sendMeassage(message);
		return new ResponseEntity<String>(result, HttpStatus.OK);

	}

	@GetMapping("/all")
	public ResponseEntity<List<String>> sendAllMessage() {
		// get all message
		List<String> list = store.showAllMessage();
		return new ResponseEntity<List<String>>(list, HttpStatus.OK);

	}
}
