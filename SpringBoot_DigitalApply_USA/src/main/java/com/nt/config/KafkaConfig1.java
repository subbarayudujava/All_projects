package com.nt.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;

public class KafkaConfig1 {
public static final String Topic = "customer-topic1";
	
	@Bean 
	public NewTopic topic() {
		return new NewTopic(Topic, 1, (short) 1);
	}
  }