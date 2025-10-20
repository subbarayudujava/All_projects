package com.nt;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class MailService {

	@Autowired
	public JavaMailSender sender;

	public void sendermail(String to, String subject, String body) {
		SimpleMailMessage msg = new SimpleMailMessage();
		msg.setTo(to);
		msg.setSubject(subject);
		msg.setText(body);
		sender.send(msg);
		System.out.println("mail sent");
	}

	public void sendermailwithfileAttachment(String to, String subject, String body, String attachment)
	        throws MessagingException {

	    File file = new File(attachment);
	    if (!file.exists()) {
	        throw new RuntimeException("Attachment file not found at path: " + attachment);
	    }

	    MimeMessage msg = sender.createMimeMessage();
	    MimeMessageHelper helper = new MimeMessageHelper(msg, true);
	    helper.setTo(to);
	    helper.setSubject(subject);
	    helper.setText(body);

	    FileSystemResource resource = new FileSystemResource(file);
	    helper.addAttachment(resource.getFilename(), resource);

	    sender.send(msg);
	    System.out.println("Mail with attachment sent.");
	}

}
