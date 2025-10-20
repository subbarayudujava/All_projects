package com.nt.producer_sender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component("producer")
public class MessageProducer {
   
	@Autowired
	private KafkaTemplate<String,String> template;
	
	
	@Value("${app.topic.name}")
	private String TOPIC_NAME;
	
	public String sendMeassage(String message) {
		template.send(TOPIC_NAME,message);
		return "Sent Message to Comsumer";
		
	}
}
