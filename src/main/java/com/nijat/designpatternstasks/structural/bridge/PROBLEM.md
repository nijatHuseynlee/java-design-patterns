# Task 11: Text Editor Character Rendering

## Problem Statement

You are building a **text editor** that renders characters on screen. Each character object stores its symbol, font, size, and color. When rendering a large document with 100,000 characters, memory usage becomes a problem.

## The Problem: Memory Explosion

### Current Situation:

```java
// Each character is a separate object
Character char1 = new Character('H', "Arial", 12, "Black");
Character char2 = new Character('e', "Arial", 12, "Black");
Character char3 = new Character('l', "Arial", 12, "Black");
Character char4 = new Character('l', "Arial", 12, "Black");
Character char5 = new Character('o', "Arial", 12, "Black");
// ... 99,995 more characters

// Memory usage: 100,000 objects × 100 bytes each = 10 MB for one word "Hello"!
```

### The Issue:

In the word "Hello" written in Arial, 12pt, Black:
- The letter 'l' appears **twice**
- Both 'l' characters have **identical** properties: 'l', "Arial", 12, "Black"
- Yet we create **two separate objects** storing the same data
- This is **wasteful**!

In a document with 100,000 characters:
- Most characters repeat many times
- Each character stores font, size, color (mostly the same)
- Memory waste is enormous

## Requirements

### 1. **Character Properties:**

Each character has:
- **Symbol** (char): 'A', 'B', 'C', etc.
- **Font** (String): "Arial", "Times New Roman", etc.
- **Size** (int): 10, 12, 14, etc.
- **Color** (String): "Black", "Red", "Blue", etc.
- **Position** (int x, int y): Where to draw on screen

### 2. **The Challenge:**

**Observation:** Most characters share the same properties!
- In a typical document, 90% of text is in the same font (Arial)
- 90% is the same size (12pt)
- 90% is the same color (Black)
- Only position is unique per character

**Intrinsic state** (shared across characters):
- Symbol, Font, Size, Color
- These can be shared!

**Extrinsic state** (unique per character):
- Position (x, y)
- This must be stored separately

### 3. **Your Task:**

Design a solution that:
- Reuses character objects with same intrinsic properties
- Stores only unique combinations of (symbol, font, size, color)
- Passes position as parameter when rendering (don't store it)
- Dramatically reduces memory usage

### 4. **Example:**

```java
// Rendering "Hello World" in Arial, 12pt, Black

// Instead of 11 separate Character objects...
// ...reuse shared instances:

Character H = ???.getCharacter('H', "Arial", 12, "Black");  // Created
Character e = ???.getCharacter('e', "Arial", 12, "Black");  // Created
Character l = ???.getCharacter('l', "Arial", 12, "Black");  // Created
Character o = ???.getCharacter('o', "Arial", 12, "Black");  // Created
Character space = ???.getCharacter(' ', "Arial", 12, "Black");  // Created
Character W = ???.getCharacter('W', "Arial", 12, "Black");  // Created
Character o2 = ???.getCharacter('o', "Arial", 12, "Black");  // REUSED!
Character r = ???.getCharacter('r', "Arial", 12, "Black");  // Created
Character l2 = ???.getCharacter('l', "Arial", 12, "Black");  // REUSED!
Character d = ???.getCharacter('d', "Arial", 12, "Black");  // Created

// Only 9 unique objects created (l and o reused!)
// Position passed when rendering:
l.render(30, 100);   // First 'l' at position (30, 100)
l.render(40, 100);   // Second 'l' at position (40, 100) - SAME OBJECT!
```

## Expected Output:

```
=== Creating Characters for "Hello World" ===
Creating character: 'H' [Arial, 12pt, Black]
Creating character: 'e' [Arial, 12pt, Black]
Creating character: 'l' [Arial, 12pt, Black]
Creating character: 'l' [Arial, 12pt, Black] - REUSING existing
Creating character: 'o' [Arial, 12pt, Black]
Creating character: ' ' [Arial, 12pt, Black]
Creating character: 'W' [Arial, 12pt, Black]
Creating character: 'o' [Arial, 12pt, Black] - REUSING existing
Creating character: 'r' [Arial, 12pt, Black]
Creating character: 'l' [Arial, 12pt, Black] - REUSING existing
Creating character: 'd' [Arial, 12pt, Black]

Total unique character objects created: 9

=== Rendering "Hello World" ===
Rendering 'H' at (0, 100) [Arial, 12pt, Black]
Rendering 'e' at (10, 100) [Arial, 12pt, Black]
Rendering 'l' at (20, 100) [Arial, 12pt, Black]
Rendering 'l' at (30, 100) [Arial, 12pt, Black]
Rendering 'o' at (40, 100) [Arial, 12pt, Black]
Rendering ' ' at (50, 100) [Arial, 12pt, Black]
Rendering 'W' at (60, 100) [Arial, 12pt, Black]
Rendering 'o' at (70, 100) [Arial, 12pt, Black]
Rendering 'r' at (80, 100) [Arial, 12pt, Black]
Rendering 'l' at (90, 100) [Arial, 12pt, Black]
Rendering 'd' at (100, 100) [Arial, 12pt, Black]

=== Memory Statistics ===
Characters in document: 11
Unique character objects: 9
Memory saved: 18% (2 objects reused)
```

## Success Criteria:

- Character class stores intrinsic state (symbol, font, size, color)
- Position (x, y) is NOT stored in Character (extrinsic state)
- A factory/manager that stores and reuses character instances
- When requesting same character with same properties, return existing instance
- `render(x, y)` method that takes position as parameter
- Demo showing object reuse (same object used multiple times)
- Memory statistics showing objects saved

## Real-World Applications:

- Text editors and word processors
- Game engines (rendering many similar sprites/particles)
- GUI frameworks (sharing fonts, colors, icons)
- Database connection pools
- String interning in Java
- Caching systems

Identify the pattern and implement it!
