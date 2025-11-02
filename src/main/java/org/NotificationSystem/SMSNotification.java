package org.NotificationSystem;

public class SMSNotification implements NotificationStrategy{
    @Override
    public void sendNotification(String target, String message){
        System.out.println("📱 SMS sent to " + target + " | Message: " + message);
    }
}
