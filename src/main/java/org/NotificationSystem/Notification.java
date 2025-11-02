package org.NotificationSystem;

public class Notification {
    private int messageId;
    private String message;
    private NotificationStrategy strategy;

    public Notification(int messageId, String message, NotificationStrategy strategy){
        this.messageId = messageId;
        this.message = message;
        this.strategy = strategy;
    }

    // Very tightly coupled ( class is doing multiple jobs holding data + handling logics ).
    // It also violates Open close principal od SOLID principal
//    public void sendNotification(String type, String target){
//        if (type.equalsIgnoreCase("EMAIL")) {
//            System.out.println("📧 Email sent to " + target + " | Message: " + message);
//        } else if (type.equalsIgnoreCase("SMS")) {
//            System.out.println("📱 SMS sent to " + target + " | Message: " + message);
//        } else if (type.equalsIgnoreCase("PUSH")) {
//            System.out.println("🔔 Push notification to " + target + " | Message: " + message);
//        } else {
//            System.out.println("❌ Unknown notification type: " + type);
//        }
//    }

    public void send(String target){
        strategy.sendNotification(target, this.message);
    }
    public void setStrategy(NotificationStrategy strategy){
        this.strategy=strategy;
    }


}
