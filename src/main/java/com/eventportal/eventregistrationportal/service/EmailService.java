package com.eventportal.eventregistrationportal.service;

public interface EmailService {

    void sendOtpEmail(String toEmail, String otp);

}