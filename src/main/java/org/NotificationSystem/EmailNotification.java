package org.NotificationSystem;

public class EmailNotification implements NotificationStrategy{

    @Override
    public void sendNotification(String target, String message){
        System.out.println("📧 Email sent to " + target + " | Message: " + message);
    }
}
