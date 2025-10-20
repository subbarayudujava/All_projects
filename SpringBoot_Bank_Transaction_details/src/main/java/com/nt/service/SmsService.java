package com.nt.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

@Service
public class SmsService {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String fromNumber;

    public void sendSms(String to, String body) {
        try {
            Twilio.init(accountSid, authToken);

            Message.creator(
                    new PhoneNumber(to),       // To mobile number
                    new PhoneNumber(fromNumber), // From Twilio number
                    body
            ).create();

            System.out.println("✅ SMS sent to " + to);
        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to send SMS: " + e.getMessage());
        }
    }
}
