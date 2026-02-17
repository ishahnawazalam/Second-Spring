// Note :: this file not use for this project:

package com.example.challenge;

public class AppMain {
    public static void main(String[] args) {
//        NotificationService emailService = new EmailNotificationService();
        NotificationService instagramService = new InstagramNotificationService();

        /* Don't use this type of object creation i.e.,
         " UserService userService = new UserService(instagramService);"
        of UserService class when u don't create a
        parameterized constructor in UserService and
        tm chahte ho ki ye bina constructor mei object
        inject kiye hee dependency inject ho jaye i.e., Field injection ke through
        object inject ho jaye means ke field ke uppar hee @Autowired likh denge
        Note :: U can simply remove this file too if u
        use this way of injecting dependency i.e., field wala */
//


//        UserService userService = new UserService();
        UserService userService = new UserService(instagramService);

        userService.notifyUser("Wa Alaikum assalam");

    }
}


