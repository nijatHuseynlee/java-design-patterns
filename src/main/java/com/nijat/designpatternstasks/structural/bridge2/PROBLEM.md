# Task 12: Cross-Platform Notification System

## Problem Statement

You are building a **message system** that can send different types of messages (Text, Email, Push) through different platforms (SMS Service, Email Service, Slack API, Mobile Push API).

## The Problem: Abstraction and Implementation Coupling

### Current Bad Design (Inheritance Explosion):

```
Notification
├── TextNotification
│   ├── SMSTextNotification
│   ├── SlackTextNotification
│   └── PushTextNotification
├── EmailNotification
│   ├── SMSEmailNotification (doesn't make sense!)
│   ├── EmailEmailNotification
│   └── SlackEmailNotification
└── PushNotification
    ├── SMSPushNotification (doesn't make sense!)
    ├── SlackPushNotification
    └── PushPushNotification
```

**Problems:**
- Class explosion: 3 message types × 4 platforms = 12 classes!
- Adding new message type = 4 new classes
- Adding new platform = 3 new classes
- Tight coupling between message type and platform
- Many nonsensical combinations

## The Real Problem:

You have **two independent hierarchies** that need to work together:

**Hierarchy 1: Message Types (Abstraction)**
- Text message (simple text)
- Email message (subject + body + attachments)
- Push message (title + body + badge)

**Hierarchy 2: Platforms (Implementation)**
- SMS Service
- Email Service
- Slack API
- Mobile Push API

**Currently:** They're mixed together through inheritance
**We need:** Keep them separate but connected

## Requirements

### 1. **Message Types (Abstraction Hierarchy):**

**TextMessage:**
- Content: just text
- Can be sent via: SMS, Slack

**EmailMessage:**
- Content: subject, body, attachments
- Can be sent via: Email Service, Slack

**PushNotification:**
- Content: title, body, badge count
- Can be sent via: Mobile Push API, Slack

### 2. **Platform Services (Implementation Hierarchy):**

**SMSService:**
- Sends text via SMS gateway
- Max 160 characters

**EmailService:**
- Sends via SMTP
- Supports attachments

**SlackService:**
- Posts to Slack channel
- Supports formatting

**MobilePushService:**
- Sends via Firebase/APNs
- Supports badges and alerts

### 3. **Your Challenge:**

Design a solution where:
- Message types and platforms are **independent hierarchies**
- Can add new message types **without** modifying platforms
- Can add new platforms **without** modifying message types
- Any message type can work with any compatible platform
- No class explosion

### 4. **Expected Usage:**

```java
// Create platform services
??? smsService = new SMSService();
??? emailService = new EmailService();
??? slackService = new SlackService();
??? pushService = new MobilePushService();

// Send text message via SMS
??? textMsg1 = new TextMessage(smsService);
textMsg1.setContent("Hello via SMS");
textMsg1.send();

// Send same type of message via different platform
??? textMsg2 = new TextMessage(slackService);
textMsg2.setContent("Hello via Slack");
textMsg2.send();

// Send email via email service
??? email1 = new EmailMessage(emailService);
email1.setSubject("Meeting");
email1.setBody("Tomorrow at 3pm");
email1.send();

// Send email via Slack (formatted as message)
??? email2 = new EmailMessage(slackService);
email2.setSubject("Meeting");
email2.setBody("Tomorrow at 3pm");
email2.send();

// Send push message
??? push = new PushNotification(pushService);
push.setTitle("New Message");
push.setBody("You have a new message");
push.setBadge(5);
push.send();
```

### 5. **Expected Output:**

```
=== Sending Text Messages ===
[SMS Service] Sending text: "Hello via SMS"
[Slack Service] Posting message: "Hello via Slack"

=== Sending Email Messages ===
[Email Service] Sending email
  Subject: Meeting
  Body: Tomorrow at 3pm
  Attachments: []
[Slack Service] Posting message:
  Subject: Meeting
  Body: Tomorrow at 3pm

=== Sending Push Notifications ===
[Mobile Push Service] Sending push message
  Title: New Message
  Body: You have a new message
  Badge: 5
```

## Success Criteria:

- Two separate hierarchies: Messages (abstraction) and Services (implementation)
- Message classes hold reference to service (composition, not inheritance)
- Message types can work with multiple platforms
- Platform services are independent of message types
- Easy to add new message type (just one class)
- Easy to add new platform (just one class)
- No class explosion
- Clear separation of concerns

## Real-World Applications:

- Cross-platform rendering (shapes on different graphics APIs)
- Database access (abstract queries, different DB implementations)
- Device drivers (logical device, hardware implementation)
- Remote controls (device control logic, actual device APIs)
- Window systems (window abstraction, OS windowing implementation)
- Payment processing (payment logic, different payment gateways)

## Key Insight:

Instead of:
```
TextMessage extends Notification
SMSTextMessage extends TextMessage
```

Think:
```
TextMessage has-a MessageService
TextMessage sends via service.send()
```

Identify the pattern and implement it!
