# Task 24: Restaurant Order System

## Problem Statement

You are building a **restaurant management system**. Waiters take orders from customers and pass them to the kitchen for preparation. Currently, waiters call the kitchen methods directly — there is no order queue, no way to cancel a pending order, and the kitchen cannot prioritize or replay orders if something goes wrong.

## The Problem

```java
public class Waiter {
    private Kitchen kitchen;

    public void takeOrder(String dish) {
        kitchen.prepare(dish);   // called immediately — no queue, no cancel
    }

    public void cancelOrder(String dish) {
        // No way to cancel — kitchen already started
    }
}
```

**Problems:**
- Orders execute immediately — no queue to hold, inspect, or cancel them
- No record of what was ordered — kitchen cannot replay failed orders
- Waiter is tightly coupled to `Kitchen` — adding a new back-of-house station (bar, grill) requires changing the waiter
- No undo (cancel) support for pending orders

## Requirements

### 1. `Command` interface:

```java
public interface Command {
    void execute();
    void undo();
    String getDescription();
}
```

### 2. Receiver classes (stations — no pattern logic here):

| Class | Methods | Responsibility |
|---|---|---|
| `Kitchen` | `prepareDish(String dish)`, `cancelDish(String dish)` | Hot food |
| `Bar` | `prepareDrink(String drink)`, `cancelDrink(String drink)` | Beverages |

### 3. Concrete commands:

| Command | `execute()` | `undo()` |
|---|---|---|
| `OrderDishCommand` | kitchen prepares the dish | kitchen cancels the dish |
| `OrderDrinkCommand` | bar prepares the drink | bar cancels the drink |

### 4. `Waiter` (Invoker):

```java
public class Waiter {
    public void takeOrder(Command command) { ... }  // queues the command, does NOT execute yet
    public void sendOrders() { ... }                // executes all queued commands, clears queue
    public void cancelLastOrder() { ... }           // removes last queued command without executing
    public void printOrderSlip() { ... }            // prints all queued (pending) commands
}
```

Rules:
- `takeOrder()` only queues — nothing executes until `sendOrders()` is called
- `cancelLastOrder()` removes the last queued command without executing or undoing it
- `sendOrders()` clears the queue after executing
- `printOrderSlip()` shows the current pending queue

### 5. `OrderHistory` (optional helper):

A separate log that the waiter updates after `sendOrders()`, used to replay or review past orders.

## Expected Output

```
=== Restaurant Order System ===

[TABLE 5] Waiter taking orders...
[QUEUE] OrderDishCommand  → Grilled Salmon
[QUEUE] OrderDrinkCommand → Sparkling Water
[QUEUE] OrderDishCommand  → Beef Steak
[QUEUE] OrderDrinkCommand → Red Wine

=== Order Slip (Table 5) ===
1. OrderDishCommand  → Grilled Salmon
2. OrderDrinkCommand → Sparkling Water
3. OrderDishCommand  → Beef Steak
4. OrderDrinkCommand → Red Wine

[CANCEL] Removed last order: OrderDrinkCommand → Red Wine

[SEND] Sending 3 orders to kitchen/bar...
[KITCHEN] Preparing: Grilled Salmon
[BAR]     Preparing: Sparkling Water
[KITCHEN] Preparing: Beef Steak
[SEND] All orders sent.

[TABLE 7] Waiter taking orders...
[QUEUE] OrderDishCommand  → Margherita Pizza
[QUEUE] OrderDrinkCommand → Orange Juice

[SEND] Sending 2 orders to kitchen/bar...
[KITCHEN] Preparing: Margherita Pizza
[BAR]     Preparing: Orange Juice
[SEND] All orders sent.

=== Order History ===
Table 5:
  1. OrderDishCommand  → Grilled Salmon
  2. OrderDrinkCommand → Sparkling Water
  3. OrderDishCommand  → Beef Steak
Table 7:
  1. OrderDishCommand  → Margherita Pizza
  2. OrderDrinkCommand → Orange Juice
```

## Success Criteria

- `Waiter` holds only `Command` references — no direct reference to `Kitchen` or `Bar`
- `takeOrder()` never executes a command — execution happens only on `sendOrders()`
- `cancelLastOrder()` removes from the queue without calling `execute()` or `undo()`
- `sendOrders()` clears the queue after execution
- `MainApp` demonstrates: queuing → printing the slip → cancelling last order → sending → a second table's orders → order history

Identify the pattern and implement it!
