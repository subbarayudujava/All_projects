package com.nt.service;

import java.util.Arrays;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class PuchaseServiceIMPl implements IPurchaseserviceI {

	@Autowired
	private JavaMailSender sender;

	@Value("${spring.mail.username}")
	private String fromEmailId;

	@Override
	public String shoping(String[] items, double[] price, String[] toEmailids) throws Exception {
		double totalAmount = 0.0;

		// Calculate total amount
		for (double price1 : price) {
			totalAmount = totalAmount + price1;
		}

		// Prepare the message
		String message = Arrays.toString(items) + " are purchased having price " + Arrays.toString(price)
				+ " with the total bill amount: " + totalAmount;

		String senderMailid = null ;
		try {
			senderMailid = senderMailid(message, toEmailids, fromEmailId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}// trigger the mail msg
		
		return "Purchase successful. Email notifications sent." + message + ".....:" + senderMailid;
	}

	private String senderMailid(String msg, String[] toEmailids, String fromEmailId) throws Exception {

		MimeMessage message = sender.createMimeMessage();// represent empty mail message
		MimeMessageHelper helper = new MimeMessageHelper(message, true);// represent mail message allowing the
																		// attachment
		helper.setSentDate(new Date());
		helper.setFrom(fromEmailId);
		helper.setTo(toEmailids);
		helper.setSubject("open the mail to see and know it");
		// set multiple part of body
		helper.setText(msg);// set text port
		helper.addAttachment("subbu.jpg", new ClassPathResource("subbu.jpg"));// send message
		sender.send(message);

		return "mail message is sent";
	}
}
