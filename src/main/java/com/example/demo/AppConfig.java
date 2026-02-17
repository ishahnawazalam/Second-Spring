package com.example.demo;

import com.example.challenge.NotificationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@ComponentScan(basePackages = "com.example")
public class AppConfig {

    // Life cycle class ka object bna kar return kar rha hu
    // Poore method ko mark kar diya hai bean annotation se. Iss way se bhi app bean create kar ke spring container ko de sakte ho.
    // If u see, class ke uppar @component annotation nhi likha. Seedha Configuration file mei bean bna diya with the help of method. So yha se jo bhi method return karega wo spring manage karne lag jayega
    @Bean(initMethod = "init",destroyMethod = "cleanUp")
    public LifecycleBean lifecycleBean(NotificationService notificationService){
        return new LifecycleBean(notificationService);
    }
}
