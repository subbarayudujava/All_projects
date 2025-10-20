package com.nt.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class MessageSenderRunner implements CommandLineRunner {

	@Autowired
	private JmsTemplate template;

	//@Scheduled(cron = "*/10 * * * * *")
	@Override
	public void run(String... args)throws Exception {
		template.send("msg1", ses -> ses.createTextMessage("from sender at::" + new Date()));
		System.out.println("Sender as send the message");
	}

	}
