# Task 9: Home Theater System

## Problem Statement

You have a complex **home theater system** with many components: DVD player, projector, screen, amplifier, lights, and popcorn maker. Watching a movie requires coordinating all these components with many steps.

## The Problem: Complex Subsystem Interaction

### Current Situation (Without Pattern):

To watch a movie, users must:

```java
// 1. Prepare the room
lights.dim(10);
screen.down();

// 2. Setup projector
projector.on();
projector.setInput("DVD");
projector.wideScreenMode();

// 3. Setup audio
amplifier.on();
amplifier.setDvd();
amplifier.setSurroundSound();
amplifier.setVolume(5);

// 4. Start DVD
dvdPlayer.on();
dvdPlayer.play("The Matrix");

// 5. Make popcorn
popcornMaker.on();
popcornMaker.pop();
```

**After movie, reverse everything:**
```java
popcornMaker.off();
dvdPlayer.stop();
dvdPlayer.eject();
dvdPlayer.off();
amplifier.off();
projector.off();
screen.up();
lights.on();
```

## Requirements

### 1. **Complex Subsystems:**

Create these independent components:

**Projector:**
- `on()`, `off()`
- `setInput(String source)`
- `wideScreenMode()`

**DVDPlayer:**
- `on()`, `off()`
- `play(String movie)`
- `stop()`, `eject()`

**Amplifier:**
- `on()`, `off()`
- `setDvd()`, `setVolume(int level)`
- `setSurroundSound()`

**Lights:**
- `on()`, `off()`
- `dim(int level)`

**Screen:**
- `up()`, `down()`

**PopcornMaker:**
- `on()`, `off()`
- `pop()`

### 2. **Simplified Interface:**

Users should be able to:

```java
// Instead of 15+ method calls...
// ...just do this:
homeTheater.watchMovie("The Matrix");

// And this:
homeTheater.endMovie();
```

### 3. **Your Task:**

Design a solution that:
- Keeps all subsystem classes as they are (you can't modify them)
- Provides a simple, unified interface for common operations
- Hides the complexity of subsystem interactions
- Coordinates multiple subsystems behind the scenes

## Expected Usage:

```java
public class Main {
    public static void main(String[] args) {
        // Create all subsystems
        Projector projector = new Projector();
        DVDPlayer dvdPlayer = new DVDPlayer();
        Amplifier amplifier = new Amplifier();
        Lights lights = new Lights();
        Screen screen = new Screen();
        PopcornMaker popcornMaker = new PopcornMaker();

        // Create the simplified interface
        ??? homeTheater = new ???(
            projector, dvdPlayer, amplifier,
            lights, screen, popcornMaker
        );

        // Simple usage - one method does everything!
        homeTheater.watchMovie("Inception");

        // Later...
        homeTheater.endMovie();
    }
}
```

### Expected Output:

```
=== Starting Movie: Inception ===
Lights dimming to 10%
Screen coming down
Projector turning on
Projector setting input to DVD
Projector setting to widescreen mode
Amplifier turning on
Amplifier setting DVD input
Amplifier setting surround sound
Amplifier volume set to 5
DVD Player turning on
Playing movie: Inception
Popcorn maker turning on
Popping popcorn!
=== Movie Started ===

=== Ending Movie ===
Popcorn maker turning off
DVD Player stopping
DVD Player ejecting disc
DVD Player turning off
Amplifier turning off
Projector turning off
Screen going up
Lights turning on
=== Movie Ended ===
```

## Key Challenges:

1. How to simplify complex subsystem interactions?
2. How to provide a clean interface without modifying existing classes?
3. How to coordinate multiple objects in a specific sequence?
4. How to hide implementation details from the client?

## Success Criteria:

- All subsystem classes implemented (6 classes)
- A unified interface that simplifies operations
- `watchMovie()` method coordinates all subsystems
- `endMovie()` method cleanly shuts down everything
- Client code is simple (1-2 method calls instead of 15+)
- Subsystem classes remain unchanged (no modifications needed)

## Real-World Applications:

- Complex library wrappers (simplifying APIs)
- Framework initialization (Spring Boot auto-configuration)
- Compiler interfaces (hiding lexer, parser, code generator)
- Database connection management
- E-commerce checkout process

Identify the pattern and implement it!
