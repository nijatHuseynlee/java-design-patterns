# Task 21: Online Order Lifecycle

## Problem Statement

You are building an **e-commerce order management system**. Each order passes through several statuses — from payment pending all the way to delivered or refunded. The logic for what is allowed at each step is implemented as a growing chain of `if/else` blocks inside the `Order` class. Every time a new status or action is added, all existing methods must be touched.

## The Problem

```java
public class Order {
    private String status = "PENDING_PAYMENT";

    public void pay() {
        if (status.equals("PENDING_PAYMENT")) {
            status = "PROCESSING";
            System.out.println("Payment received.");
        } else if (status.equals("CANCELLED")) {
            System.out.println("Cannot pay: order is cancelled.");
        } else {
            System.out.println("Cannot pay: order is " + status);
        }
    }

    public void ship() {
        if (status.equals("PROCESSING")) {
            status = "SHIPPED";
            System.out.println("Order shipped.");
        } else {
            System.out.println("Cannot ship: order is " + status);
        }
    }

    public void cancel() {
        if (status.equals("DELIVERED") || status.equals("REFUNDED")) {
            System.out.println("Cannot cancel: order is " + status);
        } else if (status.equals("CANCELLED")) {
            System.out.println("Already cancelled.");
        } else {
            status = "CANCELLED";
            System.out.println("Order cancelled.");
        }
    }

    // deliver(), refund() ... same mess, growing every sprint
}
```

**Problems:**
- Adding a new state (e.g. `RETURN_REQUESTED`) requires editing every method
- Illegal transitions silently pass or require manual guards everywhere
- Behaviour for a given state is scattered across all methods instead of collected in one place

## Requirements

### 1. `OrderState` interface:

```java
public interface OrderState {
    void pay(Order order);
    void ship(Order order);
    void deliver(Order order);
    void cancel(Order order);
    void refund(Order order);
    String getStatus();
}
```

### 2. Concrete states to implement:

| State | `getStatus()` |
|-------|--------------|
| `PendingPaymentState` | `"PENDING_PAYMENT"` |
| `ProcessingState` | `"PROCESSING"` |
| `ShippedState` | `"SHIPPED"` |
| `DeliveredState` | `"DELIVERED"` |
| `CancelledState` | `"CANCELLED"` |
| `RefundedState` | `"REFUNDED"` |

### 3. Transition table:

| Current state    | pay()           | ship()          | deliver()       | cancel()        | refund()        |
|-----------------|-----------------|-----------------|-----------------|-----------------|-----------------|
| PENDING_PAYMENT | → PROCESSING    | ❌ invalid      | ❌ invalid      | → CANCELLED     | ❌ invalid      |
| PROCESSING      | ❌ invalid      | → SHIPPED       | ❌ invalid      | → CANCELLED     | ❌ invalid      |
| SHIPPED         | ❌ invalid      | ❌ invalid      | → DELIVERED     | ❌ invalid      | ❌ invalid      |
| DELIVERED       | ❌ invalid      | ❌ invalid      | ❌ invalid      | ❌ invalid      | → REFUNDED      |
| CANCELLED       | ❌ invalid      | ❌ invalid      | ❌ invalid      | ❌ invalid      | ❌ invalid      |
| REFUNDED        | ❌ invalid      | ❌ invalid      | ❌ invalid      | ❌ invalid      | ❌ invalid      |

❌ invalid — print an error message, do **not** throw an exception.

### 4. `Order` (Context):

```java
public class Order {
    private OrderState state;
    private final String orderId;

    public Order(String orderId) { ... }   // starts in PendingPaymentState

    // Delegates every action to the current state
    public void pay() { state.pay(this); }
    public void ship() { state.ship(this); }
    public void deliver() { state.deliver(this); }
    public void cancel() { state.cancel(this); }
    public void refund() { state.refund(this); }

    public void setState(OrderState state) { ... }
    public String getStatus() { ... }
    public String getOrderId() { ... }
}
```

## Expected Output

```
=== Order ORD-1001 Created ===
Status: PENDING_PAYMENT

[ORD-1001] Payment received      PENDING_PAYMENT → PROCESSING
[ORD-1001] Order shipped         PROCESSING      → SHIPPED
[ORD-1001] Attempt to pay again...
❌ [ORD-1001] Cannot pay: order is already SHIPPED
[ORD-1001] Order delivered       SHIPPED         → DELIVERED
[ORD-1001] Refund requested      DELIVERED       → REFUNDED
❌ [ORD-1001] Cannot cancel: order is already REFUNDED

=== Order ORD-1002 Created ===
Status: PENDING_PAYMENT

[ORD-1002] Payment received      PENDING_PAYMENT → PROCESSING
[ORD-1002] Order cancelled       PROCESSING      → CANCELLED
❌ [ORD-1002] Cannot ship: order is already CANCELLED
❌ [ORD-1002] Cannot refund: order is already CANCELLED
```

## Success Criteria

- `Order` contains zero `if/else` or `switch` on status — all branching lives inside state classes
- Adding a new state requires creating one new class and updating only the states that transition into/out of it
- Invalid transitions print a clear error message and leave the order state unchanged
- `MainApp` demonstrates two orders: one reaching `REFUNDED`, one reaching `CANCELLED` with attempted illegal transitions after each terminal state

Identify the pattern and implement it!
