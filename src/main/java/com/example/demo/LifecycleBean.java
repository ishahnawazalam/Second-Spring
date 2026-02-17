package com.example.demo;

import com.example.challenge.NotificationService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;


public class LifecycleBean {
    // dependency daal rha iss class mei
    private NotificationService notificationService;

    public LifecycleBean(NotificationService notificationService) {
        System.out.println("Constructor called: Dependency Injected");
        this.notificationService = notificationService;
    }

    public void init(){
        System.out.println("Init called: Bean initialized");
        notificationService.send("Hello from init: BeanLifeCycle class");
    }

    public void performTask(){
        System.out.println("Bean is Ready for use!");
    }

    public void cleanUp(){
        System.out.println("cleanUp() is being called!");
    }

}
