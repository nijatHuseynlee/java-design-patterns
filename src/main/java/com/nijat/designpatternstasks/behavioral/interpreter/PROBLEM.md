# Task 27: Boolean Query Filter Engine

## Problem Statement

You are building a **product search engine** that lets users filter products using simple boolean queries. Queries are composed at runtime — users combine conditions with `AND`, `OR`, and `NOT` operators. Currently, every filter combination is hardcoded as a separate `if` block. Adding a new filter type or combination requires modifying existing code.

## The Problem

```java
public List<Product> filter(List<Product> products, String category, double maxPrice, boolean inStock) {
    List<Product> result = new ArrayList<>();
    for (Product p : products) {
        if (p.getCategory().equals(category)
                && p.getPrice() <= maxPrice
                && (!inStock || p.isInStock())) {
            result.add(p);
        }
    }
    return result;
    // Adding a new filter (e.g. brand, rating) = modify this method
    // Combining filters differently = write another method
}
```

**Problems:**
- Filter logic is hardcoded — new combinations require new methods
- Cannot compose filters dynamically at runtime
- `AND`, `OR`, `NOT` logic is tangled inside one method
- No reusable, testable filter units

## Requirements

### 1. `Expression` interface:

```java
public interface Expression {
    boolean interpret(Product product);
}
```

### 2. Terminal expressions (leaf nodes — evaluate one condition):

| Class | `interpret()` |
|---|---|
| `CategoryExpression` | `product.getCategory().equalsIgnoreCase(category)` |
| `MaxPriceExpression` | `product.getPrice() <= maxPrice` |
| `InStockExpression` | `product.isInStock() == true` |
| `MinRatingExpression` | `product.getRating() >= minRating` |

### 3. Non-terminal expressions (composite nodes — combine others):

| Class | `interpret()` |
|---|---|
| `AndExpression` | `left.interpret(p) && right.interpret(p)` |
| `OrExpression` | `left.interpret(p) \|\| right.interpret(p)` |
| `NotExpression` | `!expression.interpret(p)` |

### 4. `Product` (context):

```java
public class Product {
    private String name;
    private String category;
    private double price;
    private double rating;
    private boolean inStock;
    // constructor + getters
}
```

### 5. `ProductFilter` (client):

```java
public class ProductFilter {
    public List<Product> filter(List<Product> products, Expression expression) {
        return products.stream()
                .filter(expression::interpret)
                .collect(Collectors.toList());
    }
}
```

## Expected Output

```
=== Product Catalog ===
Laptop        | Electronics | 1200.00 | rating: 4.5 | in stock
Phone         | Electronics |  800.00 | rating: 4.2 | in stock
Headphones    | Electronics |  150.00 | rating: 3.8 | out of stock
Desk Chair    | Furniture   |  350.00 | rating: 4.7 | in stock
Bookshelf     | Furniture   |  200.00 | rating: 4.0 | out of stock
Java Book     | Books       |   45.00 | rating: 4.9 | in stock
Design Book   | Books       |   55.00 | rating: 4.6 | in stock

--- Query 1: Electronics AND in stock ---
Expression: CategoryExpression(Electronics) AND InStockExpression
Laptop        | Electronics | 1200.00 | rating: 4.5 | in stock
Phone         | Electronics |  800.00 | rating: 4.2 | in stock

--- Query 2: price <= 200 AND rating >= 4.5 ---
Expression: MaxPriceExpression(200.0) AND MinRatingExpression(4.5)
Java Book     | Books       |   45.00 | rating: 4.9 | in stock
Design Book   | Books       |   55.00 | rating: 4.6 | in stock

--- Query 3: Furniture OR Books ---
Expression: CategoryExpression(Furniture) OR CategoryExpression(Books)
Desk Chair    | Furniture   |  350.00 | rating: 4.7 | in stock
Bookshelf     | Furniture   |  200.00 | rating: 4.0 | out of stock
Java Book     | Books       |   45.00 | rating: 4.9 | in stock
Design Book   | Books       |   55.00 | rating: 4.6 | in stock

--- Query 4: NOT Electronics AND in stock ---
Expression: NOT(CategoryExpression(Electronics)) AND InStockExpression
Desk Chair    | Furniture   |  350.00 | rating: 4.7 | in stock
Java Book     | Books       |   45.00 | rating: 4.9 | in stock
Design Book   | Books       |   55.00 | rating: 4.6 | in stock

--- Query 5: (Electronics AND in stock) OR (Books AND rating >= 4.5) ---
Expression: (CategoryExpression(Electronics) AND InStockExpression) OR (CategoryExpression(Books) AND MinRatingExpression(4.5))
Laptop        | Electronics | 1200.00 | rating: 4.5 | in stock
Phone         | Electronics |  800.00 | rating: 4.2 | in stock
Java Book     | Books       |   45.00 | rating: 4.9 | in stock
Design Book   | Books       |   55.00 | rating: 4.6 | in stock
```

## Success Criteria

- `ProductFilter` depends only on `Expression` — no knowledge of specific filter types
- Adding a new filter (e.g. `BrandExpression`) requires only one new class — no existing code changes
- `AndExpression`, `OrExpression`, `NotExpression` work with **any** `Expression` — terminal or composite
- Queries 4 and 5 demonstrate nesting: `NOT` wrapping a terminal, and `OR` wrapping two `AND` composites
- Each expression class overrides `toString()` to describe itself — used in the query label output

Identify the pattern and implement it!
