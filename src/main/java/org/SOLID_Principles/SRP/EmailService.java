package org.SOLID_Principles.SRP;

public class EmailService {
    public void sendEmail(String email, String message){
        System.out.println("Email send to " + email + " with message " + message);
    }
}
