# Task 6: Third-Party Payment Gateway Integration

## Problem Statement

Your e-commerce application has a standard `PaymentGateway` interface that all payment processors must implement. However, you need to integrate **three different third-party payment libraries** (Stripe, PayPal, Square), and each has a **completely different API**.

## The Problem: Incompatible Interfaces

### Your Application's Expected Interface:
```java
public interface PaymentGateway {
    boolean processPayment(String customerId, double amount);
    String getTransactionId();
}
```

### Third-Party Libraries (Incompatible):

**Stripe SDK:**
```java
public class StripeAPI {
    public StripeResponse charge(String token, int amountInCents, String currency);
    public String getChargeId();
}
```

**PayPal SDK:**
```java
public class PayPalService {
    public PayPalResult executePayment(String email, BigDecimal amount);
    public String getReferenceNumber();
}
```

**Square SDK:**
```java
public class SquareClient {
    public boolean pay(int cents, String accountId);
    public long getReceiptId();
}
```

**Problem:** Each library has different:
- Method names (`charge` vs `executePayment` vs `pay`)
- Parameter types (`int cents` vs `double amount` vs `BigDecimal`)
- Return types (`StripeResponse` vs `PayPalResult` vs `boolean`)
- Transaction ID methods (`getChargeId` vs `getReferenceNumber` vs `getReceiptId`)

## Requirements

### 1. **Make Third-Party Libraries Compatible**
- Your application code should work with all three payment providers
- Without changing the third-party library code (you don't own it!)
- Without changing your application's `PaymentGateway` interface (other code depends on it)

### 2. **Unified Interface**
```java
// Your application code should work like this:
PaymentGateway gateway = ??? // Could be Stripe, PayPal, or Square
boolean success = gateway.processPayment("customer123", 99.99);
String transactionId = gateway.getTransactionId();
```

### 3. **Easy Switching**
- Switch between payment providers without changing application code
- Just change which implementation you instantiate

## Your Task

1. **Identify** which structural pattern solves this problem (hint: it's about making incompatible interfaces work together)
2. **Implement**:
   - Create mock third-party classes (StripeAPI, PayPalService, SquareClient) with different interfaces
   - Create adapters to make them compatible with `PaymentGateway`
   - Each adapter "wraps" a third-party library and translates calls
3. **Demonstrate**:
   - Using all three payment providers through the same interface
   - Application code doesn't know which provider it's using
   - Easy switching between providers

## Example Usage (Conceptual):

```java
// Application code works with PaymentGateway interface
public class CheckoutService {
    private PaymentGateway gateway;

    public CheckoutService(PaymentGateway gateway) {
        this.gateway = gateway;
    }

    public void checkout(String customerId, double amount) {
        boolean success = gateway.processPayment(customerId, amount);
        if (success) {
            System.out.println("Payment successful: " + gateway.getTransactionId());
        }
    }
}

// Using Stripe
PaymentGateway stripeGateway = ??? // Adapter for Stripe
CheckoutService checkout1 = new CheckoutService(stripeGateway);
checkout1.checkout("cust123", 99.99);

// Using PayPal (same application code!)
PaymentGateway paypalGateway = ??? // Adapter for PayPal
CheckoutService checkout2 = new CheckoutService(paypalGateway);
checkout2.checkout("cust456", 149.99);
```

## Hints

- This pattern is about making **incompatible interfaces** compatible
- Pattern name sounds like "electrical adapter" or "plug adapter"
- You create a wrapper class that implements your interface and delegates to the third-party class
- The adapter "translates" method calls between interfaces
- You mentioned you've used this pattern before for payment processing!

## Success Criteria

- Three third-party classes with different interfaces (mock implementations)
- Three adapter classes that make them compatible
- All adapters implement the same `PaymentGateway` interface
- Application code works with any adapter without knowing which one
- Clear demonstration of switching between providers
- Proper conversion between different data types (double ↔ int cents, String ↔ long, etc.)

## Real-World Benefits

This pattern is extremely useful when:
- Integrating third-party libraries with incompatible APIs
- Working with legacy code you can't modify
- Switching between different implementations (cloud providers, databases, etc.)
- Creating a unified interface over multiple disparate systems

Good luck! This is one of the most practical structural patterns you'll use!
