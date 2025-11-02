package org.SOLID_Principles.SRP;

public class UserService {
    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserService(UserRepository userRepository, EmailService emailService){
        this.userRepository = userRepository;
        this.emailService=emailService;
    }

    public void registerUser(User user){
        userRepository.saveUser(user);
        emailService.sendEmail(user.getEmail(), "Welcome to " + user.getName() + "!");
    }
}
