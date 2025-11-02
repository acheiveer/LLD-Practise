package org.SOLID_Principles.SRP;

public class Main {
    public static void main(String[] args) {
       User user1 = new User("Prabhakar" , 979979789 , "XYZ@gmail.com");

       UserRepository userRepository = new UserRepository();
       EmailService emailService = new EmailService();

       UserService userService = new UserService(userRepository, emailService);
       userService.registerUser(user1);
    }
}
