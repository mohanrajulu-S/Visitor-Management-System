package com.example.visitormanagementsystem.Service;

import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

@Service
@EnableAsync
public class NotificationService
{

    public void sendCheckInNotification(String visitorEmail)
    {
        // Simulate email sending
        System.out.println("Email sent to visitor: " + visitorEmail);
    }
}
