# Task 17: E-Commerce Order Processing System (Multi-Pattern)

## Problem

You are building an e-commerce order processing system. The system has grown complex with many interconnected features. Your task is to design a clean architecture using multiple design patterns working together.

## System Requirements

### 1. Order Building (Complex Object Construction)
Orders have many optional components:
- Customer info (required)
- Multiple items (required)
- Shipping address (required)
- Billing address (optional, defaults to shipping)
- Gift message (optional)
- Promo code (optional)

### 2. Order Enhancements (Dynamic Features)
Orders can have additional features added dynamically:
- **Gift Wrapping**: Adds $5.99 to order, description shows "[Gift Wrapped]"
- **Express Shipping**: Adds $15.00 to order, description shows "[Express]"
- **Insurance**: Adds 2% of order value, description shows "[Insured]"

These can be combined: an order can be gift wrapped AND have express shipping AND insurance.

### 3. Shipping Cost Calculation (Interchangeable Algorithms)
Different shipping strategies based on customer type:
- **Standard Shipping**: $5.99 flat rate
- **Free Shipping**: $0 (for premium members)
- **Weight-Based Shipping**: $0.50 per kg

### 4. Order Notifications (Event Broadcasting)
When an order is placed, multiple systems need to be notified:
- **InventorySystem**: Updates stock levels
- **CustomerNotification**: Sends confirmation email
- **AnalyticsSystem**: Records order for reporting

### 5. Order Validation (Sequential Checks)
Before processing, orders must pass validation chain:
- **StockValidator**: Check if items are in stock
- **PaymentValidator**: Verify payment method is valid
- **AddressValidator**: Confirm shipping address is deliverable

If any validator fails, the order is rejected with a reason.

## Expected Patterns

This task requires you to identify and implement the appropriate patterns. You should use **at least 5 different patterns** from what you've learned.

## Expected Usage

```java
public class MainApp {
    public static void main(String[] args) {
        // Setup notification listeners
        OrderSubject orderSubject = new OrderSubject();
        orderSubject.subscribe(new InventorySystem());
        orderSubject.subscribe(new CustomerNotification());
        orderSubject.subscribe(new AnalyticsSystem());

        // Setup validation chain
        OrderValidator validator = createValidationChain();

        // Build an order
        Order order = new Order.Builder()
            .customer("John Doe", "john@example.com")
            .addItem("Laptop", 999.99)
            .addItem("Mouse", 29.99)
            .shippingAddress("123 Main St, NYC")
            .giftMessage("Happy Birthday!")
            .promoCode("SAVE10")
            .build();

        // Set shipping strategy
        order.setShippingStrategy(new FreeShipping());

        // Add enhancements (decorators)
        OrderComponent enhancedOrder = new GiftWrapDecorator(
            new InsuranceDecorator(order)
        );

        // Validate order
        ValidationResult result = validator.validate(enhancedOrder);
        if (!result.isValid()) {
            System.out.println("Order rejected: " + result.getReason());
            return;
        }

        // Process and notify
        System.out.println("Order Total: $" + enhancedOrder.calculateTotal());
        System.out.println("Description: " + enhancedOrder.getDescription());
        orderSubject.notifyOrderPlaced(enhancedOrder);
    }
}

// Expected Output:
// Order Total: $1056.58
//   (999.99 + 29.99 + 5.99 gift wrap + 20.60 insurance (2% of 1029.99) + 0 shipping)
// Description: [Insured][Gift Wrapped] Order for John Doe: Laptop, Mouse | "Happy Birthday!"
// [InventorySystem] Reducing stock for: Laptop, Mouse
// [CustomerNotification] Sending email to john@example.com: Your order has been placed!
// [AnalyticsSystem] Recording order: $1056.58
```

## Components to Implement

### Core Classes
- `Order`: The base order with customer, items, addresses, etc.
- `OrderComponent` (interface): Base for order and decorators
- `Item`: Simple class with name and price

### Pattern Implementations
Identify which patterns to use and implement the necessary classes.

## Hints

Think about:
- How do you construct complex objects with many optional fields?
- How do you add features dynamically without modifying the base class?
- How do you swap algorithms at runtime?
- How do you notify multiple systems of an event?
- How do you process a request through multiple handlers?

## Grading Criteria

- Correct identification and implementation of 5+ patterns
- Patterns work together seamlessly
- Clean separation of concerns
- Code is extensible (easy to add new decorators, validators, strategies, observers)
