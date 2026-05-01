# Task 20: Text Editor Undo/Redo System

## Problem Statement

You are building a **text editor** that lets users type, delete, and edit content. There is currently no way to undo or redo changes — if a user accidentally deletes text or makes a mistake, it is gone forever. Users are frustrated and demand undo/redo support.

## The Problem

```java
public class TextEditor {
    private String content = "";
    private int cursorPosition = 0;

    public void type(String text) {
        content += text;
        cursorPosition = content.length();
    }

    public void delete(int chars) {
        content = content.substring(0, content.length() - chars);
        cursorPosition = content.length();
    }

    public String getContent() { return content; }

    // No undo. No redo. No history.
    // Any mistake is permanent.
}
```

Users lose work constantly:

```java
editor.type("Hello, World!");    // content: "Hello, World!"
editor.delete(7);                // content: "Hello,"
// Oops — meant to delete only 1 char, not 7
// No way back. Work is lost.
```

There is no snapshot mechanism, no history tracking, and no way to restore a previous state.

## Requirements

### 1. `EditorMemento`:

An immutable snapshot of the editor's state. The caretaker holds mementos but **cannot read or modify their contents** — it treats them as opaque tokens.

```java
// Caretaker can store it but cannot inspect internals
EditorMemento snapshot = editor.save();
editor.restore(snapshot); // only the editor knows how to use it
```

Fields to capture: `content`, `cursorPosition`

### 2. `TextEditor` (Originator):

```java
public class TextEditor {
    public void type(String text) { ... }
    public void delete(int chars) { ... }
    public void replace(String oldText, String newText) { ... }
    public EditorMemento save() { ... }        // creates a snapshot
    public void restore(EditorMemento m) { ... } // restores from snapshot
    public String getContent() { ... }
    public int getCursorPosition() { ... }
}
```

### 3. `EditorHistory` (Caretaker):

Manages two stacks — undo and redo — with a configurable max history size.

| Method | Behaviour |
|--------|-----------|
| `save(EditorMemento)` | Push to undo stack. Clear redo stack. Drop oldest if over limit. |
| `undo()` | Pop from undo stack → return it. Push current state to redo stack. |
| `redo()` | Pop from redo stack → return it. Push current state to undo stack. |
| `canUndo()` | Returns `true` if undo stack is non-empty |
| `canRedo()` | Returns `true` if redo stack is non-empty |
| `printReport()` | Shows undo depth, redo depth, max size |

### 4. New edit clears the redo stack

Any call to `save()` after an undo must discard all redo history — this is standard editor behaviour.

## Expected Output

```
=== Text Editor Started (max history: 5) ===

[EDITOR] Typed "Hello"          → "Hello" (cursor: 5)
[HISTORY] Saved snapshot #1 | undo: 1, redo: 0

[EDITOR] Typed ", World"        → "Hello, World" (cursor: 12)
[HISTORY] Saved snapshot #2 | undo: 2, redo: 0

[EDITOR] Typed "!"              → "Hello, World!" (cursor: 13)
[HISTORY] Saved snapshot #3 | undo: 3, redo: 0

[EDITOR] Deleted 1 char         → "Hello, World" (cursor: 12)
[HISTORY] Saved snapshot #4 | undo: 4, redo: 0

[UNDO] Restored → "Hello, World!" (cursor: 13) | undo: 3, redo: 1
[UNDO] Restored → "Hello, World" (cursor: 12)  | undo: 2, redo: 2
[UNDO] Restored → "Hello" (cursor: 5)          | undo: 1, redo: 3

=== History Report ===
Undo steps : 1
Redo steps : 3
Max size   : 5

[REDO] Restored → "Hello, World" (cursor: 12)  | undo: 2, redo: 2

[EDITOR] Typed " Goodbye"       → "Hello, World Goodbye" (cursor: 20)
[HISTORY] Saved snapshot #5 | undo: 3, redo: 0  ← redo stack cleared

[UNDO] Restored → "Hello, World" (cursor: 12)  | undo: 2, redo: 1

=== Final State ===
Content         : "Hello, World"
Cursor position : 12
```

## Success Criteria

- `EditorMemento` is immutable — no setters, fields are `private final`
- `EditorHistory` (caretaker) stores mementos but cannot access their internal fields
- Any new edit after an undo clears the redo stack
- `undo()` and `redo()` correctly swap states between the two stacks
- History is bounded — oldest entry is dropped when max size is reached
- `MainApp` demonstrates: normal edits → undo chain → redo → new edit (clears redo) → undo again

Identify the pattern and implement it!
