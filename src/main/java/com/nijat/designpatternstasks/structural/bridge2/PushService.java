package com.nijat.designpatternstasks.structural.bridge2;

public class PushService implements PushSender {
    @Override
    public void sendPush(String title, String body, int badge) {
        System.out.println("[Slack Service] Posting push-style message:");
        System.out.println("  Title: " + title);
        System.out.println("  Body: " + body);
        System.out.println("  Badge: " + badge);
    }
}
