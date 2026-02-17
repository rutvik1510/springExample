package org.example;

public class EmailService {
    public void sendEmail(String to, String body) {
        System.out.println("[EmailService] Sending email to " + to + " with body: " + body);
    }
}
