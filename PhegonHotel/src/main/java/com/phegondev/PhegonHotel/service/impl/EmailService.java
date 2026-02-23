package com.phegondev.PhegonHotel.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendBookingConfirmation(String toEmail, String bookingCode) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("your.email@gmail.com"); // Your Gmail
            message.setTo(toEmail);
            message.setSubject("Booking Confirmed - Phegon Hotel");
            message.setText("Dear Customer,\n\nYour booking is confirmed!\nConfirmation Code: " + bookingCode
                    + "\n\nThank you!");

            mailSender.send(message);
            System.out.println("Email sent successfully to " + toEmail);
        } catch (Exception e) {
            System.err.println("Error sending email: " + e.getMessage());
        }
    }
}