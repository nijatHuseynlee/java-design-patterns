package com.nijat.designpatternstasks.structural.bridge2;

public class EmailMessage extends Message<EmailSender> {
    private String subject;
    private String body;

    public EmailMessage(EmailSender sender) {
        super(sender);
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public void send() {
        this.sender.sendEmail(subject, body);
    }
}
