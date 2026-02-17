package org.example;

public class NotificationService {
    public void sendNotification(String to, String message) {
        System.out.println("[NotificationService] Sending notification to " + to + ": " + message);
    }
}
