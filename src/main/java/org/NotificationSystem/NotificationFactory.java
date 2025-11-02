package org.NotificationSystem;

public class NotificationFactory {
    public static NotificationStrategy getNotificationStrategy(String type){
        return switch (type.toUpperCase()){
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SMSNotification();
            case "PUSH" -> new PushNotification();
            default -> throw new IllegalArgumentException("Unknow notification type" + type);
        };
    }
}
