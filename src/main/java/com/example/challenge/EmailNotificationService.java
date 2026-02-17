package com.example.challenge;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotificationService implements NotificationService{
    public void send(String message){
        System.out.println("Email: "+ message);
    }

}
