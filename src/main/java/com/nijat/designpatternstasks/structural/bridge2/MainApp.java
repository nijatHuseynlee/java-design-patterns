package com.nijat.designpatternstasks.structural.bridge2;

public class MainApp {
    public static void main(String[] args) {
        MessageSender smsService = new SmsService();
        MessageSender slackService = new SlackService();
        EmailSender emailService = new EmailService();
        EmailSender slackEmailService = new SlackService();
        PushSender pushService = new PushService();

        System.out.println("=== Sending Text Messages ===");
        TextMessage textMsg1 = new TextMessage(smsService);
        textMsg1.setContent("Hello via SMS");
        textMsg1.send();

        TextMessage textMsg2 = new TextMessage(slackService);
        textMsg2.setContent("Hello via Slack");
        textMsg2.send();

        System.out.println();


        System.out.println("=== Sending Email Messages ===");
        // Send email via email service
        EmailMessage email1 = new EmailMessage(emailService);
                email1.setSubject("Meeting");
                email1.setBody("Tomorrow at 3pm");
                email1.send();

        // Send email via Slack (formatted as message)
        EmailMessage email2 = new EmailMessage(slackEmailService);
                email2.setSubject("Meeting");
                email2.setBody("Tomorrow at 3pm");
                email2.send();

        System.out.println();

        System.out.println("=== Sending Push Notifications ===");
        // Send push message
        PushNotification push = new PushNotification(pushService);
                push.setTitle("New Message");
                push.setBody("You have a new message");
                push.setBadge(5);
                push.send();

    }
}
