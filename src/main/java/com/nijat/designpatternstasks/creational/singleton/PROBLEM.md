# Task 5: Application Configuration Manager

## Problem Statement

You are building a **Configuration Manager** for an application that loads settings from a file (database URL, API keys, timeouts, etc.).

**The Problem:** Multiple parts of the application need access to configuration, but you must ensure:
1. **Only ONE instance** exists (avoid loading config file multiple times)
2. **Global access point** (any part of app can get config)
3. **Thread safety** (multiple threads accessing simultaneously)
4. **Lazy initialization** (create only when needed, not at app startup)

## Why Only One Instance?

### Bad Scenario (Multiple Instances):
```java
// ❌ Problem: Multiple config instances
Config config1 = new Config(); // Loads file (expensive!)
Config config2 = new Config(); // Loads file again (wasteful!)
Config config3 = new Config(); // Loads file again!

config1.setDatabaseURL("mysql://localhost");
// config2 still has old value - inconsistent state!
// config3 also has old value!

// Which one is the "real" config? Chaos!
```

### Good Scenario (Single Instance):
```java
// ✅ Solution: Only one instance exists
Config config1 = Config.getInstance();
Config config2 = Config.getInstance();
Config config3 = Config.getInstance();

// All three variables point to THE SAME instance
config1 == config2 == config3  // true!

config1.setDatabaseURL("mysql://localhost");
// config2 and config3 also see the change - consistent!
```

## Requirements

### 1. **Single Instance Guarantee**
- No matter how many times you call `getInstance()`, you get the same object
- Impossible to create multiple instances using `new`

### 2. **Global Access**
- Any part of the application can access the instance
- No need to pass the config object around

### 3. **Thread Safety**
- Multiple threads calling `getInstance()` simultaneously should be safe
- Should not create multiple instances even with concurrent access

### 4. **Lazy Initialization**
- Instance created only when first requested
- Not created at application startup (saves resources if never used)

## Your Task

1. **Identify** which creational pattern solves this (hint: it's in the pattern name!)
2. **Implement** a Configuration Manager with:
   - Private constructor (prevent `new Config()`)
   - Static method to get the single instance
   - Thread-safe implementation
   - Store some config data (database URL, API key, timeout)
3. **Demonstrate**:
   - Getting instance from multiple places
   - Proving they're the same instance (use `==`)
   - Thread safety (simulate with multiple threads)
   - Modify config in one place, see changes everywhere

## Example Usage (Conceptual):

```java
// From different parts of the application:

// Module A
Config config = Config.getInstance();
config.setDatabaseURL("mysql://localhost:3306");

// Module B (different class, different method)
Config config = Config.getInstance();
String dbURL = config.getDatabaseURL(); // "mysql://localhost:3306" ✓

// Module C
Config config = Config.getInstance();
// Same instance as A and B!

// Try to create new instance?
Config config2 = new Config(); // ❌ Should not compile! Constructor is private
```

## Implementation Approaches to Consider:

### Approach 1: Eager Initialization
```java
// Instance created at class loading time
private static final Config instance = new Config();
```
- ✅ Thread-safe
- ❌ Not lazy (created even if never used)

### Approach 2: Lazy Initialization (Not Thread-Safe)
```java
private static Config instance;

public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```
- ✅ Lazy
- ❌ Not thread-safe (can create multiple instances!)

### Approach 3: Thread-Safe Lazy (Your Goal!)
```java
// How to make it both lazy AND thread-safe?
// Hint: Use synchronized or double-checked locking
```

## Success Criteria

- Only one instance can exist (enforce with private constructor)
- Global access through `getInstance()`
- Thread-safe implementation
- Lazy initialization (create when first needed)
- Demo proves same instance everywhere
- Store and retrieve config data

## Bonus Challenges

1. **Test thread safety**: Create multiple threads calling `getInstance()` simultaneously
2. **Implement multiple approaches**: Eager, Lazy, Double-Checked Locking
3. **Add serialization safety**: Prevent creating new instance during deserialization
4. **Enum approach**: Simplest thread-safe implementation (Java's best practice)

## Hints

- Pattern name literally means "single" or "only one"
- Private constructor prevents `new`
- Static method provides access
- Consider `synchronized` keyword for thread safety
- Java enum is inherently singleton!

Good luck! This is the most unique creational pattern - it's about **preventing** object creation rather than facilitating it!
