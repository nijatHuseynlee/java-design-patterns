package com.nijat.designpatternstasks.structural.bridge2;

public class SmsService implements MessageSender {
    @Override
    public void sendText(String content) {
        if(content == null || content.isEmpty()) {
            throw new NullPointerException("[SMS Service] error: empty content");
        }

        if (content.length() > 160) {
            throw new IllegalArgumentException("[SMS Service] error: SMS exceeds 160 characters");
        }

        System.out.println("[SMS Service] Sending text: \"" + content + "\"");
    }
}
