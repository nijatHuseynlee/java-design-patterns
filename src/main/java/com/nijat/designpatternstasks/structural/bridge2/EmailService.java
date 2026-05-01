package com.nijat.designpatternstasks.structural.bridge2;

public class EmailService implements EmailSender {
    @Override
    public void sendEmail(String subject, String body) {
        System.out.println("[Email Service] Posting message:");
        System.out.println("  Subject: " + subject);
        System.out.println("  Body: " + body);
    }
}
