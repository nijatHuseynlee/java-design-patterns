# Task 7: Coffee Shop Ordering System

## Problem Statement

You are building an ordering system for a coffee shop. Customers can order a base coffee (Espresso, House Blend, Decaf) and **add various condiments** (Milk, Mocha, Whipped Cream, Caramel, Vanilla). Each condiment adds to the price and changes the description.

## The Problem: Explosion of Subclasses

### Bad Approach (Inheritance Nightmare):
```
Coffee
├── Espresso
├── EspressoWithMilk
├── EspressoWithMocha
├── EspressoWithMilkAndMocha
├── EspressoWithMilkAndMochaAndWhippedCream
├── HouseBlend
├── HouseBlendWithMilk
├── HouseBlendWithMocha
├── HouseBlendWithMilkAndMocha
...
```

**Problems:**
- ❌ Class explosion (3 coffees × 2^5 condiment combinations = 96 classes!)
- ❌ Hard to add new condiments (need more classes)
- ❌ Hard to add new combinations
- ❌ Code duplication everywhere
- ❌ Not flexible (can't add/remove condiments at runtime)

## Requirements

### 1. **Base Coffees** (Starting Points):
- **Espresso**: $1.99 - "Espresso"
- **House Blend**: $0.89 - "House Blend Coffee"
- **Decaf**: $1.05 - "Decaf Coffee"

### 2. **Condiments** (Add-ons):
- **Milk**: +$0.10
- **Mocha**: +$0.20
- **Whipped Cream**: +$0.15
- **Caramel**: +$0.25
- **Vanilla**: +$0.15

### 3. **Dynamic Combination**:
```java
// Start with Espresso
Coffee coffee = new Espresso();  // $1.99

// Add Mocha
coffee = ??? // Wrap with Mocha: $1.99 + $0.20 = $2.19

// Add Whipped Cream
coffee = ??? // Wrap with Whipped Cream: $2.19 + $0.15 = $2.34

// Add another Mocha (double mocha!)
coffee = ??? // Wrap with Mocha again: $2.34 + $0.20 = $2.54

System.out.println(coffee.getDescription());
// "Espresso, Mocha, Whipped Cream, Mocha"

System.out.println(coffee.cost());
// 2.54
```

### 4. **Flexibility**:
- Add condiments at runtime
- Add multiple of the same condiment (double milk, triple mocha)
- Each condiment "wraps" the coffee and adds its cost/description
- Easy to add new condiments without changing existing code

## Your Task

1. **Identify** which structural pattern solves this (hint: it "decorates" objects with additional behavior)
2. **Implement**:
   - Abstract `Coffee` component with `cost()` and `getDescription()`
   - At least 2-3 concrete coffee types (Espresso, House Blend, Decaf)
   - Abstract condiment decorator
   - At least 3-4 concrete decorators (Milk, Mocha, Whipped Cream, etc.)
   - Each decorator wraps a Coffee and adds its cost/description
3. **Demonstrate**:
   - Creating different coffee combinations
   - Adding multiple condiments
   - Same condiment multiple times
   - Different base coffees with same condiments

## Example Usage (Conceptual):

```java
// Order 1: Double Mocha Espresso with Whipped Cream
Coffee coffee1 = new Espresso();
coffee1 = new Mocha(coffee1);
coffee1 = new Mocha(coffee1);  // Double mocha!
coffee1 = new WhippedCream(coffee1);
System.out.println(coffee1.getDescription() + " = $" + coffee1.cost());
// "Espresso, Mocha, Mocha, Whipped Cream = $2.54"

// Order 2: House Blend with Milk and Vanilla
Coffee coffee2 = new HouseBlend();
coffee2 = new Milk(coffee2);
coffee2 = new Vanilla(coffee2);
System.out.println(coffee2.getDescription() + " = $" + coffee2.cost());
// "House Blend Coffee, Milk, Vanilla = $1.14"

// Order 3: Decaf with everything!
Coffee coffee3 = new Decaf();
coffee3 = new Milk(coffee3);
coffee3 = new Mocha(coffee3);
coffee3 = new WhippedCream(coffee3);
coffee3 = new Caramel(coffee3);
coffee3 = new Vanilla(coffee3);
System.out.println(coffee3.getDescription() + " = $" + coffee3.cost());
// "Decaf Coffee, Milk, Mocha, Whipped Cream, Caramel, Vanilla = $1.90"
```

## Hints

- This pattern **wraps** objects to add behavior
- Pattern name sounds like "decorating" or "adorning"
- Uses composition instead of inheritance
- Decorators implement the same interface as the object they wrap
- Can stack multiple decorators (wrap a wrapper!)
- Think of Russian nesting dolls (матрёшка)
- Java I/O uses this pattern: `new BufferedReader(new FileReader(file))`

## Success Criteria

- Abstract `Coffee` component
- Concrete coffee classes (Espresso, House Blend, Decaf)
- Abstract `CondimentDecorator` extending `Coffee`
- Concrete decorator classes wrapping coffee and adding cost/description
- Decorators can wrap other decorators (stacking)
- No class explosion (just a few classes, many combinations)
- Easy to add new condiments (just add one new decorator class)
- Demo shows various combinations

## Key Differences from Adapter:

| Pattern | Purpose | Changes |
|---------|---------|---------|
| **Adapter** (Task 6) | Make incompatible interfaces compatible | Interface (method signatures) |
| **This Pattern** (Task 7) | Add behavior/functionality dynamically | Behavior (cost, description) |

## Real-World Uses:

- Java I/O streams: `BufferedReader`, `LineNumberReader` wrapping `Reader`
- GUI components: Adding borders, scrollbars to windows
- Middleware: Adding logging, caching, authentication layers
- Web requests: Adding compression, encryption, logging

Good luck! This pattern is incredibly useful for adding functionality without modifying existing code!