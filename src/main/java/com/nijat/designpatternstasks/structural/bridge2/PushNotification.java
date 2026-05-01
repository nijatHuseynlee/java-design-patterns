package com.nijat.designpatternstasks.structural.bridge2;

public class PushNotification extends Message<PushSender> {
    private String title;
    private String body;
    private int badge;

    public PushNotification(PushSender sender) {
        super(sender);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public int getBadge() {
        return badge;
    }

    public void setBadge(int badge) {
        this.badge = badge;
    }

    @Override
    public void send() {
        this.sender.sendPush(title, body, badge);
    }
}
