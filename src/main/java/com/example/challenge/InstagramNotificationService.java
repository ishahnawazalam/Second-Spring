package com.example.challenge;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class InstagramNotificationService implements NotificationService{

    @Override
    public void send(String message) {
        System.out.println("Instagram: "+ message);
    }
}
