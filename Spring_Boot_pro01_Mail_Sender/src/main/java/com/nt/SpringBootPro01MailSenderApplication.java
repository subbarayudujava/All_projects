package com.nt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class SpringBootPro01MailSenderApplication {

	@Autowired
	private MailService mailService;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootPro01MailSenderApplication.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void triggermail() {
		try {
			mailService.sendermail("subbarayudujanapati78@gmail.com", "Janapati Subbarayudu", "Spring Boot course1");

			mailService.sendermailwithfileAttachment("subbarayudujanapati78@gmail.com", "Janapati Subbarayudu",
					"Microservice","F:\\Subbarayudu.docx");

		} catch (Exception e) {
			System.err.println("Error while sending email: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
