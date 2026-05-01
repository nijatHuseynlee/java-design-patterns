# Task 22: E-Commerce Product Tax & Discount Report

## Problem Statement

You are working on an **e-commerce platform** that sells different types of products: electronics, food, and books. The finance team keeps requesting new operations on these products — tax calculation, discount calculation, export reports — and each request means modifying all existing product classes. The product hierarchy is stable and should not change every time a new operation is needed.

## The Problem

```java
public class Electronics {
    private String name;
    private double price;

    public double calculateTax() {
        return price * 0.18; // 18% VAT
    }

    public double calculateDiscount() {
        return price * 0.10; // 10% discount
    }
    // Next sprint: export to JSON? Add another method here.
    // And in Food. And in Book. Every class touched every sprint.
}
```

**Problems:**
- Every new operation (tax, discount, export, audit log...) requires modifying every product class
- Product classes grow with unrelated responsibilities
- Adding a new operation is a high-risk change — all product classes must be touched and retested

## Requirements

### 1. Product element classes (do NOT add new methods to these after setup):

| Class | Fields |
|---|---|
| `Electronics` | `name`, `price` |
| `Food` | `name`, `price`, `expiryDays` |
| `Book` | `name`, `price`, `author` |

### 2. `ProductVisitor` interface:

```java
public interface ProductVisitor {
    void visit(Electronics electronics);
    void visit(Food food);
    void visit(Book book);
}
```

### 3. Each product implements `accept()`:

```java
public void accept(ProductVisitor visitor) {
    visitor.visit(this);
}
```

### 4. Visitor implementations:

| Visitor | Behaviour |
|---|---|
| `TaxCalculatorVisitor` | Electronics: 18%, Food: 1%, Book: 0% |
| `DiscountVisitor` | Electronics: 10%, Food: 5%, Book: 15% |
| `SummaryReportVisitor` | Prints a formatted summary line per product |

### 5. `ProductCatalog` (object structure):

Holds a list of products and exposes:
```java
public void addProduct(Product product) { ... }
public void applyVisitor(ProductVisitor visitor) { ... } // calls accept() on each product
```

## Expected Output

```
=== Tax Report ===
[Electronics] Laptop          price: 1200.00  tax (18%):  216.00  total: 1416.00
[Food]        Milk            price:    1.50  tax  (1%):    0.02  total:    1.52
[Book]        Clean Code      price:   45.00  tax  (0%):    0.00  total:   45.00

=== Discount Report ===
[Electronics] Laptop          price: 1200.00  discount (10%):  120.00  final:  1080.00
[Food]        Milk            price:    1.50  discount  (5%):    0.08  final:     1.43
[Book]        Clean Code      price:   45.00  discount (15%):    6.75  final:    38.25

=== Product Summary ===
[Electronics] Laptop          | price: 1200.00 | category: Electronics
[Food]        Milk            | price:    1.50 | expires in: 7 days
[Book]        Clean Code      | price:   45.00 | author: Robert C. Martin
```

## Success Criteria

- Product classes (`Electronics`, `Food`, `Book`) contain **no business logic** beyond `accept()` and getters — no tax, discount, or report methods
- Adding a new operation requires creating **one new visitor class only** — zero changes to product classes
- `ProductCatalog.applyVisitor()` drives the traversal — callers pass a visitor and get results without looping themselves
- `MainApp` runs all three visitors on the same catalog

Identify the pattern and implement it!
