package com.eventportal.eventregistrationportal.serviceimpl;

import com.eventportal.eventregistrationportal.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Override
    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
                "Event Registration Portal - OTP Verification"
        );

        message.setText(
                "Your OTP is: "
                        + otp
                        + "\n\nValid for 5 minutes."
        );

        mailSender.send(message);
    }
}