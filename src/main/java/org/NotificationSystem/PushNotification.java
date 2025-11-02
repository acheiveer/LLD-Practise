package org.NotificationSystem;

public class PushNotification implements NotificationStrategy{
    @Override
    public void sendNotification(String target, String message){
        System.out.println("🔔 Push notification to " + target + " | Message: " + message);
    }
}
