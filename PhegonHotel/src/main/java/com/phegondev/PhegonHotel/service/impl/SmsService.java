package com.phegondev.PhegonHotel.service.impl;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SmsService {

    // 1. Inject values from application.properties
    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String fromPhoneNumber;

    // 2. Initialize Twilio automatically when the app starts
    @PostConstruct
    public void initTwilio() {
        try {
            Twilio.init(accountSid, authToken);
            System.out.println("Twilio initialized successfully");
        } catch (Exception e) {
            System.err.println("Error initializing Twilio: " + e.getMessage());
        }
    }

    // 3. Method to send SMS
    public void sendSms(String toPhoneNumber, String messageBody) {
        try {
            // ROBUSTNESS CHECK:
            // Twilio requires E.164 format (e.g., +919876543210).
            // If the user forgot the '+', we assume it's an Indian number and fix it.
            if (!toPhoneNumber.startsWith("+")) {
                toPhoneNumber = "+91" + toPhoneNumber;
            }

            Message message = Message.creator(
                    new PhoneNumber(toPhoneNumber), // To (User)
                    new PhoneNumber(fromPhoneNumber), // From (Twilio)
                    messageBody // The Message
            ).create();

            System.out.println("SMS sent successfully to " + toPhoneNumber + ". SID: " + message.getSid());

        } catch (Exception e) {
            System.err.println("Error sending SMS to " + toPhoneNumber + ": " + e.getMessage());
        }
    }
}