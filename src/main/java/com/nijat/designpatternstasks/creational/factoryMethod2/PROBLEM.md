# Task 2: Payment Processing System

## Problem Statement

You are building a **Payment Processing System** for an e-commerce platform that needs to support multiple payment methods: Credit Card, PayPal, Bank Transfer, Cryptocurrency, and Apple Pay.

## Requirements

1. **Different Payment Methods** with different processing logic:
   - **Credit Card**: requires card number, CVV, expiry date, processes through bank gateway
   - **PayPal**: requires email, password, processes through PayPal API
   - **Bank Transfer**: requires account number, routing number, takes 2-3 days
   - **Cryptocurrency**: requires wallet address, blockchain confirmation
   - **Apple Pay**: requires device token, biometric authentication

2. **Payment Processing Workflow**:
   - Validate payment details
   - Process the payment
   - Send confirmation
   - Log transaction
   - Each payment type has its own validation and processing rules

3. **Dynamic Payment Selection**:
   - The system should create the appropriate payment processor based on user's choice at runtime
   - User selects payment method (String: "CREDIT_CARD", "PAYPAL", "BANK_TRANSFER", etc.)
   - System creates the correct payment processor without client code knowing the concrete class

4. **Extensibility**:
   - Adding new payment methods should be easy
   - Client code shouldn't change when new payment methods are added
   - Avoid long if-else or switch statements in client code

## Your Task

1. **Analyze** the problem and identify which creational design pattern(s) would be most appropriate
2. **Think** about:
   - How to create different payment processors based on runtime input?
   - How to avoid tight coupling between client code and concrete payment classes?
   - How to make it easy to add new payment methods in the future?
3. **Design** your solution (think about classes, interfaces, relationships)
4. **Implement** the solution in Java
5. **Create** a demo class that:
   - Shows processing payments with at least 3 different payment methods
   - Demonstrates dynamic selection based on user input
   - Shows how easy it is to extend with a new payment method

## Example Usage (Conceptual):

```java
// User selects payment method
String paymentType = "CREDIT_CARD"; // Could be from user input

// System creates appropriate payment processor
// ??? How to do this elegantly without if-else chains?

// Process payment
processor.processPayment(amount);
```

## Hints

- Think about **object creation** and **decoupling**
- Consider how to delegate object creation to another class or method
- Think about the **Open/Closed Principle**: open for extension, closed for modification
- This is NOT about complex object construction with many parameters (that's Builder)
- This IS about creating different types of objects based on conditions

## Success Criteria

- Your solution demonstrates proper use of a creational design pattern
- Client code doesn't need to know about concrete payment processor classes
- Adding a new payment method requires minimal changes to existing code
- No long if-else or switch statements in client code for object creation
- Code is clean, maintainable, and follows SOLID principles

Good luck! Think carefully about which pattern best solves this problem.
