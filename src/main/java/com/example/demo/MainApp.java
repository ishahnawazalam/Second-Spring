package com.example.demo;

import com.example.challenge.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.logging.Level;

public class MainApp {
    public static void main(String[] args) {

//       ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanContext.xml")

        // loading configuration class not xml
//        ApplicationContext context =
//                new AnnotationConfigApplicationContext(AppConfig.class);

        // Bean Fetching way-1
//        GreetingService greetingService = (GreetingService) context.getBean("myBean");
//        greetingService.sayHello();

        //Bean Fetching way-2
//        GreetingService greetingService = context.getBean(GreetingService.class);
//        greetingService.sayHello();

//        From FirstSprint folder
//        // challenge wala

        // Using way-1
//        UserService userService1 = (UserService) context.getBean("UserServiceInstagram");
//        userService1.notifyUser("Wa Alaikum assalam");

        //using way-2
//        UserService userService1 = context.getBean(UserService.class);
//        userService1.notifyUser("Wa Alaikum assalam");

//        UserService userService2 = (UserService) context.getBean("UserServiceEmail");
//        userService2.notifyUser("Wa Alaikum assalam");


// ******************* Lifecylce of Bean *************
        System.out.println("Starting Spring Application Context");
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Retrieving LifeCycle Bean");
        LifecycleBean lifecycleBean = context.getBean(LifecycleBean.class);
        lifecycleBean.performTask();

        System.out.println("Closing Spring Context");

    }
}
