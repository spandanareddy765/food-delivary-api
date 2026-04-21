package com.fooddelivary.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("FoodExpress - Your OTP Code");
        message.setText("Your OTP for FoodExpress login is: " + otp
                + "\n\nThis code expires in 10 minutes.\n\nDo not share this code with anyone.");
        mailSender.send(message);
    }
}
