package com.nt.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MessageSenderRunner {

	@Autowired
	private JmsTemplate template;

	@Scheduled(cron = "*/10 * * * * *")
	public void showMessage() throws Exception {
		template.send("ms1", ses -> ses.createTextMessage("from sender at::" + new Date()));
		System.out.println("Sender as send the message");
	}

}
