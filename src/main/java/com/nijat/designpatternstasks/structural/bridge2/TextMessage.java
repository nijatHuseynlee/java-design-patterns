package com.nijat.designpatternstasks.structural.bridge2;

public class TextMessage extends Message<MessageSender> {
    private String content;

    public TextMessage(MessageSender messageSender) {
        super(messageSender);
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void send() {
        this.sender.sendText(content);
    }
}
