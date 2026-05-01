# Task 4: Cross-Platform UI Theme System

## Problem Statement

You are building a **UI Component Library** that must support multiple themes (Dark Mode, Light Mode, High Contrast). The challenge: all UI components in a theme must **work together** and have a **consistent look**.

## The Problem: Components Must Match

When user selects "Dark Theme":
- Button should be dark styled
- TextField should be dark styled
- Checkbox should be dark styled
- **All components must match the same theme!**

**Bad scenario (components don't match):**
```java
Button darkButton = new DarkButton();
TextField lightTextField = new LightTextField();  // ❌ Mixing themes!
Checkbox darkCheckbox = new DarkCheckbox();
// UI looks broken - inconsistent styling
```

## Requirements

### 1. **Three UI Themes (Families)**:
- **Dark Theme**: Dark button, dark text field, dark checkbox
- **Light Theme**: Light button, light text field, light checkbox
- **High Contrast Theme**: High contrast button, text field, checkbox

### 2. **Three Component Types (Products)**:
- Button
- TextField
- Checkbox

### 3. **Consistency Guarantee**:
- All components created by a theme factory must belong to the same family
- Impossible to accidentally mix components from different themes
- Switching themes should be easy (just change the factory)

### 4. **Extensibility**:
- Adding a new theme (e.g., "Neon Theme") should be easy
- Adding a new component type (e.g., "Slider") should require minimal changes

## Your Task

1. **Analyze**: This is about creating **families of related objects** - which pattern handles this?
2. **Think**: How do you ensure all components belong to the same theme?
3. **Design**: How to create Button + TextField + Checkbox that are guaranteed to match?
4. **Implement**:
   - At least 2 theme families (Dark, Light)
   - At least 2 component types (Button, TextField)
   - A factory for each theme
5. **Demo**: Show creating complete UIs with different themes

## Example Usage (Conceptual):

```java
// User selects Dark Theme
??? factory = ??? // How to get the right factory?

// Create components - all guaranteed to be Dark theme
Button button = factory.createButton();
TextField textField = factory.createTextField();
Checkbox checkbox = factory.createCheckbox();

// All components match! ✅
button.render();      // "Rendering dark button"
textField.render();   // "Rendering dark text field"
checkbox.render();    // "Rendering dark checkbox"

// Switch to Light Theme - just change factory!
??? factory2 = ???
Button lightButton = factory2.createButton();  // Automatically light!
```

## Hints

- This pattern creates **families** of related objects
- Name contains the word "Abstract" and "Factory"
- Each factory creates a **complete family** of matching components
- Client code works with abstract interfaces, doesn't know concrete classes
- Pattern ensures objects from same family are used together

## Success Criteria

- Proper implementation of the creational pattern
- Components from same factory always match (same theme)
- Impossible to accidentally mix themes
- Easy to add new themes
- Easy to switch between themes
- Clean, working demo showing at least 2 complete themes

## Key Questions

1. How do you create **multiple related objects** that must work together?
2. How do you prevent mixing objects from different families?
3. Which pattern is specifically designed for **families** of objects?

Good luck! This pattern is more complex than the previous ones, but very powerful!
