package org.NotificationSystem;

public class Main {
    public static void main(String[] args) {
//        Notification notification = new Notification(1, "email message");
//        notification.sendNotification("EMAIL", "prabhakar@gmail.com");
//        notification.sendNotification("SMS", "9876543210");
//        notification.sendNotification("PUSH", "PrabhakarDevice");
//        notification.sendNotification("WHATSAPP", "unknownUser"); // invalid type test
//        NotificationStrategy email = new EmailNotification("PrabhakarSingh@email.com");
//        notification.sendNotification(email);
//        notification.sendNotification(new SMSNotification("9828675853"));
//        notification.sendNotification(new PushNotification("System1"));


//        // Send Email Notification
//        Notification emailNotify = new Notification(1, "Welcome to our platform!", new EmailNotification());
//        emailNotify.send("prabhakar@gmail.com");
//
//        // Send SMS Notification
//        Notification smsNotify = new Notification(2, "Your OTP is 12345", new SMSNotification());
//        smsNotify.send("9876543210");
//
//        // Send Push Notification
//        Notification pushNotify = new Notification(3, "You have a new message!", new PushNotification());
//        pushNotify.send("PrabhakarDevice");
//
//        emailNotify.setStrategy(new SMSNotification());
//        emailNotify.send("9828675853");
        NotificationStrategy emailStrategy = NotificationFactory.getNotificationStrategy("EMAIL");
        Notification notification = new Notification(1, "Welcome to Platform", emailStrategy);
        notification.send("Prabhakar@gmail.com");

        notification.setStrategy(NotificationFactory.getNotificationStrategy("sms"));
        notification.send("9828675853");

    }
}
