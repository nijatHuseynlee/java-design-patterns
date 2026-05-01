# Task 10: Image Gallery System

## Problem Statement

You are building an **image gallery application** that displays thumbnails of high-resolution images. Loading all images from disk into memory at startup is extremely slow and wasteful, especially when users might not view all images.

## The Problem: Expensive Object Creation

### Current Situation:

```java
// Loading high-resolution images is expensive
Image image1 = new RealImage("photo1.jpg");  // Takes 2 seconds to load from disk
Image image2 = new RealImage("photo2.jpg");  // Takes 2 seconds to load from disk
Image image3 = new RealImage("photo3.jpg");  // Takes 2 seconds to load from disk
Image image4 = new RealImage("photo4.jpg");  // Takes 2 seconds to load from disk
Image image5 = new RealImage("photo5.jpg");  // Takes 2 seconds to load from disk

// Application startup takes 10 seconds!
// All images loaded into memory even if user never views them
// Memory usage: 500 MB for 5 images
```

### What We Need:

```java
// Images should be created instantly
Image image1 = new ???("photo1.jpg");  // Instant! (0 seconds)
Image image2 = new ???("photo2.jpg");  // Instant!
Image image3 = new ???("photo3.jpg");  // Instant!

// Application starts in 0 seconds!

// Image loads from disk only when actually displayed
image1.display();  // NOW it loads (2 seconds)
image1.display();  // Already loaded, instant!

image2.display();  // Loads now (2 seconds)

// image3, image4, image5 never viewed = never loaded = saved memory!
```

## Requirements

### 1. **Real Image Class (Expensive):**

Create a `RealImage` class that:
- Takes a filename in constructor
- Loads image from disk when created (simulate with Thread.sleep)
- Implements `display()` method to show the image
- Prints messages showing when loading happens

```java
public class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();  // Expensive operation!
    }

    private void loadFromDisk() {
        System.out.println("Loading " + filename + " from disk...");
        // Simulate expensive operation
        Thread.sleep(2000);  // 2 seconds
        System.out.println(filename + " loaded!");
    }

    public void display() {
        System.out.println("Displaying " + filename);
    }
}
```

### 2. **Your Task:**

Design a solution that:
- Delays image loading until `display()` is called
- Makes image creation instant (no loading at construction time)
- Loads each image only once (cache it after first load)
- Client code doesn't know whether it's using real image or your solution
- Both should implement the same `Image` interface

### 3. **Expected Behavior:**

```java
Image image1 = new ???("vacation.jpg");    // Instant! No loading
Image image2 = new ???("wedding.jpg");     // Instant! No loading

System.out.println("Images created (no loading yet)");

image1.display();  // Triggers loading, then displays
// Output:
// Loading vacation.jpg from disk...
// vacation.jpg loaded!
// Displaying vacation.jpg

image1.display();  // Already loaded, just displays
// Output:
// Displaying vacation.jpg

image2.display();  // Triggers loading
// Output:
// Loading wedding.jpg from disk...
// wedding.jpg loaded!
// Displaying wedding.jpg
```

## Success Criteria:

- `Image` interface defining common operations
- `RealImage` class that loads from disk at construction
- Your solution class that delays loading until needed
- Both implement the same `Image` interface
- Client code can use both interchangeably
- Loading happens only once per image
- Clear demonstration showing:
  - Instant creation
  - Lazy loading on first display
  - No re-loading on subsequent displays

## Performance Comparison Demo:

Show the difference:

```java
// Without your solution (eager loading)
long start = System.currentTimeMillis();
RealImage real1 = new RealImage("photo1.jpg");
RealImage real2 = new RealImage("photo2.jpg");
RealImage real3 = new RealImage("photo3.jpg");
long end = System.currentTimeMillis();
System.out.println("Creation time: " + (end - start) + "ms");
// Creation time: 6000ms (2 seconds × 3 images)

// With your solution (lazy loading)
start = System.currentTimeMillis();
Image proxy1 = new ???("photo1.jpg");
Image proxy2 = new ???("photo2.jpg");
Image proxy3 = new ???("photo3.jpg");
end = System.currentTimeMillis();
System.out.println("Creation time: " + (end - start) + "ms");
// Creation time: ~0ms (instant!)
```

## Real-World Applications:

- Lazy loading of large resources (images, videos, documents)
- Database connection pooling (delay connection until needed)
- Remote object access (network calls delayed until method invoked)
- Access control (check permissions before allowing operation)
- Logging and monitoring (intercept method calls)
- Virtual memory systems (load pages on demand)

Identify the pattern and implement it!