package com.example.challenge;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("UserServiceInstagram")
public class UserService {
//    @Autowired
    NotificationService notificationService;

    // Constructor
//    @Autowired :: In-built hai for constructor injection(*Agar ek hee constructor hai to tab hee automatically inject karega) isiliye run kar jaa rha code
//    @Autowired
//    public UserService(@Qualifier("instagramNotificationService") NotificationService notificationService){
//        this.notificationService = notificationService;
//    }

// Note: If you don’t write a name?
// Spring bean ka default name className ka camelCase hota hai.
    @Autowired
    public UserService(@Qualifier("instagramNotificationService") NotificationService notificationService){
        this.notificationService = notificationService;
    }

    // If ek aur constructor aa jata hai to spring confuse ho jata hai ki konsa constructor call hona hai, to wo then automatically autowire nhi karega so then autowire annotation use karna padega
//    public UserService(){
//        System.out.println("Default Constructor");
//    }

    public void notifyUser(String message){
        notificationService.send(message);
    }
}
