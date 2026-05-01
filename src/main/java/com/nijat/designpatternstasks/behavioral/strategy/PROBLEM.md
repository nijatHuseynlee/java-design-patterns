# Task 13: E-Commerce Discount System

## Problem Statement

You are building a **discount system** for an e-commerce platform. The platform supports multiple discount types, and the discount calculation algorithm needs to be **changeable at runtime** without modifying the shopping cart code.

## The Problem: Hardcoded Algorithms

### Current Bad Design:

```java
public class ShoppingCart {
    private String discountType;

    public double calculateTotal(double subtotal) {
        if (discountType.equals("PERCENTAGE")) {
            return subtotal * 0.9;  // 10% off
        } else if (discountType.equals("FIXED")) {
            return subtotal - 20;   // $20 off
        } else if (discountType.equals("BUY_ONE_GET_ONE")) {
            return subtotal / 2;    // 50% off
        } else if (discountType.equals("SEASONAL")) {
            return subtotal * 0.75; // 25% off
        } else if (discountType.equals("VIP")) {
            return subtotal * 0.8;  // 20% off
        } else if (discountType.equals("NONE")) {
            return subtotal;
        }
        // More and more if-else...
    }
}
```

**Problems:**
- Violates Open/Closed Principle (need to modify ShoppingCart for new discounts)
- Long if-else chains
- Hard to test individual discount algorithms
- Can't add new discounts without touching existing code
- Algorithms tightly coupled to ShoppingCart

## Requirements

### 1. **Discount Types:**

**PercentageDiscount:**
- Takes percentage (e.g., 10, 20, 25)
- Calculates: `subtotal * (1 - percentage/100)`

**FixedAmountDiscount:**
- Takes fixed amount (e.g., $20, $50)
- Calculates: `subtotal - fixedAmount`
- Cannot go below zero

**BuyOneGetOneFree:**
- 50% off (simplified)
- Calculates: `subtotal / 2`

**NoDiscount:**
- Returns original price
- Calculates: `subtotal`

### 2. **Key Requirements:**

- Discount algorithm can be **changed at runtime**
- Adding new discount type = adding new class (not modifying existing)
- ShoppingCart doesn't know about specific discount implementations
- Easy to test each discount algorithm independently
- Algorithms are **interchangeable**

### 3. **Expected Usage:**

```java
ShoppingCart cart = new ShoppingCart();
cart.addItem("Laptop", 1000);
cart.addItem("Mouse", 50);
// Subtotal: $1050

// Apply percentage discount
cart.setDiscount(new PercentageDiscount(10));
System.out.println("Total: $" + cart.calculateTotal());
// Total: $945 (10% off)

// Change to fixed discount at runtime
cart.setDiscount(new FixedAmountDiscount(100));
System.out.println("Total: $" + cart.calculateTotal());
// Total: $950 ($100 off)

// Change to BOGO
cart.setDiscount(new BuyOneGetOneFree());
System.out.println("Total: $" + cart.calculateTotal());
// Total: $525 (50% off)

// No discount
cart.setDiscount(new NoDiscount());
System.out.println("Total: $" + cart.calculateTotal());
// Total: $1050 (original price)
```

### 4. **Expected Output:**

```
=== Shopping Cart ===
Items:
  - Laptop: $1000.00
  - Mouse: $50.00
Subtotal: $1050.00

=== Applying Different Discounts ===

Applying 10% discount...
Discount: -$105.00
Total: $945.00

Applying $100 fixed discount...
Discount: -$100.00
Total: $950.00

Applying Buy One Get One Free...
Discount: -$525.00
Total: $525.00

Applying No Discount...
Discount: $0.00
Total: $1050.00
```

## Success Criteria:

- Interface/abstract class for discount algorithms
- Multiple concrete discount implementations
- ShoppingCart holds reference to discount (composition)
- Can change discount at runtime via setter
- No if-else chains in ShoppingCart
- Easy to add new discount types
- Each algorithm is independently testable
- Clear demonstration of runtime algorithm switching

## Key Questions:

1. How do you encapsulate algorithms so they're interchangeable?
2. How do you avoid if-else chains when selecting algorithms?
3. How do you make algorithms changeable at runtime?
4. How do you follow Open/Closed Principle for algorithms?

## Real-World Applications:

- Payment processing (different payment methods)
- Sorting algorithms (quick sort, merge sort, bubble sort)
- Compression (zip, gzip, tar)
- Authentication (OAuth, JWT, Basic Auth)
- Route calculation (fastest, shortest, scenic)
- Tax calculation (different regions/rules)

Identify the pattern and implement it!
