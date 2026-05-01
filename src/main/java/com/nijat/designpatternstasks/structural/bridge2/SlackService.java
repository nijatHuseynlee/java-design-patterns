package com.nijat.designpatternstasks.structural.bridge2;

public class SlackService implements MessageSender, EmailSender, PushSender {

    @Override
    public void sendEmail(String subject, String body) {
        System.out.println("[Slack Service] Posting message:");
        System.out.println("  Subject: " + subject);
        System.out.println("  Body: " + body);
    }

    @Override
    public void sendPush(String title, String body, int badge) {
        System.out.println("[Slack Service] Posting push-style message:");
        System.out.println("  Title: " + title);
        System.out.println("  Body: " + body);
        System.out.println("  Badge: " + badge);
    }

    @Override
    public void sendText(String content) {
        if(content == null || content.isEmpty()) {
            throw new NullPointerException("[Slack Service] error: empty content");
        }

        System.out.println("[Slack Service] Sending text: \"" + content + "\"");
    }
}
