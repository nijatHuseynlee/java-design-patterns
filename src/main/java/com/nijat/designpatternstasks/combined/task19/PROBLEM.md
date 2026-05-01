# Task 19: Document Editor System (Multi-Pattern)

## Problem

You are building a document editor like Google Docs or Microsoft Word. The system needs to handle large documents efficiently, support templates, lazy-load images, and provide real-time notifications for features like auto-save and spell-check.

## System Requirements

### 1. Character Formatting (Memory Optimization)
Documents can contain millions of characters. Each character has:
- The character itself (e.g., 'A', 'b', '!')
- Font (Arial, Times New Roman, Courier)
- Size (12, 14, 16, 18, 24)
- Color (Black, Red, Blue)

Storing formatting for each character individually wastes memory. Characters with the same formatting should share the formatting object.

Example: A 10,000 character document with only 5 unique format combinations should only create 5 formatting objects, not 10,000.

### 2. Image Handling (Delayed Loading)
Documents can contain large images. Loading all images immediately:
- Slows down document opening
- Wastes memory for images not currently visible

Images should only load when actually accessed/displayed.

### 3. Document Templates (Cloning)
Users can create documents from templates:
- **Resume Template**: Pre-formatted sections for experience, education, skills
- **Report Template**: Title, table of contents, chapters
- **Letter Template**: Header, body, signature

Creating a new document from a template should clone the template, not modify it.

### 4. Document Structure (Sequential Access)
Documents contain multiple elements:
- Paragraphs
- Images
- Tables

Need to iterate through all elements for operations like:
- Word count
- Export to PDF
- Find and replace

### 5. Document Change Notifications (Event System)
When document content changes, multiple systems need to react:
- **AutoSaveService**: Saves document every few changes
- **SpellChecker**: Checks spelling of modified text
- **WordCounter**: Updates word count display
- **ChangeTracker**: Records changes for undo/redo

### 6. Document Construction (Complex Assembly)
Creating a document involves many optional components:
- Title (required)
- Author (required)
- Created date (auto-generated)
- Header text (optional)
- Footer text (optional)
- Page margins (optional, has defaults)
- Elements list (paragraphs, images, tables)

## Expected Usage

```java
public class MainApp {
    public static void main(String[] args) {
        // === Flyweight: Character formatting ===
        FormattingFactory factory = FormattingFactory.getInstance();

        // These should return the SAME object (cached)
        CharacterFormatting format1 = factory.getFormatting("Arial", 12, "Black");
        CharacterFormatting format2 = factory.getFormatting("Arial", 12, "Black");
        System.out.println("Same formatting object: " + (format1 == format2)); // true

        // Create formatted characters
        FormattedCharacter char1 = new FormattedCharacter('H', format1);
        FormattedCharacter char2 = new FormattedCharacter('i', format1);
        FormattedCharacter char3 = new FormattedCharacter('!', factory.getFormatting("Arial", 24, "Red"));

        System.out.println("Unique formats created: " + factory.getFormattingCount());
        // Output: Unique formats created: 2

        // === Proxy: Lazy image loading ===
        DocumentImage image = new ImageProxy("large-photo.jpg");
        System.out.println("Image created but not loaded yet");

        // Image loads only when displayed
        image.display(); // Now it loads
        // Output:
        // [ImageProxy] Loading image: large-photo.jpg
        // [RealImage] Displaying: large-photo.jpg

        // === Prototype: Clone template ===
        DocumentTemplate resumeTemplate = new ResumeTemplate();
        Document myResume = resumeTemplate.clone();
        myResume.setTitle("John's Resume");

        Document anotherResume = resumeTemplate.clone();
        anotherResume.setTitle("Jane's Resume");

        // Templates unchanged, clones are independent
        System.out.println(myResume.getTitle());      // John's Resume
        System.out.println(anotherResume.getTitle()); // Jane's Resume

        // === Builder: Construct document ===
        Document doc = new Document.Builder("Quarterly Report", "Finance Team")
            .header("Q4 2024 Financial Report")
            .footer("Confidential")
            .margins(1.0, 1.0, 1.0, 1.0)
            .addElement(new Paragraph("Introduction text..."))
            .addElement(new ImageProxy("chart.png"))
            .addElement(new Paragraph("Conclusion text..."))
            .build();

        // === Observer: Change notifications ===
        doc.subscribe(new AutoSaveService());
        doc.subscribe(new SpellChecker());
        doc.subscribe(new WordCounter());

        doc.addElement(new Paragraph("New paragraph added"));
        // Output:
        // [AutoSaveService] Document changed, scheduling save...
        // [SpellChecker] Checking spelling of new content...
        // [WordCounter] Updating word count...

        // === Iterator: Traverse elements ===
        System.out.println("\n=== Document Elements ===");
        ElementIterator iterator = doc.createIterator();
        while (iterator.hasNext()) {
            DocumentElement element = iterator.next();
            System.out.println("- " + element.getType() + ": " + element.getSummary());
        }
        // Output:
        // - Paragraph: Introduction text...
        // - Image: chart.png
        // - Paragraph: Conclusion text...
        // - Paragraph: New paragraph added
    }
}
```

## Components to Implement

### Core Classes
- `Document`: Main document class with builder
- `DocumentElement` (interface): Base for paragraphs, images, tables
- `Paragraph`, `Table`: Concrete elements
- `CharacterFormatting`: Immutable formatting (font, size, color)
- `FormattedCharacter`: Character with its formatting reference

### Pattern Implementations
Identify which patterns to use and implement the necessary classes.

## Hints

Think about:
- How do you share objects to save memory?
- How do you delay expensive operations until needed?
- How do you create copies of complex objects?
- How do you traverse a collection without exposing internals?
- How do you notify multiple listeners of changes?
- How do you construct complex objects step by step?

## Grading Criteria

- Correct identification and implementation of 6 patterns
- Flyweight actually caches and reuses formatting objects
- Proxy delays image loading until display() is called
- Prototype creates independent clones
- Patterns integrate naturally in the document editor context
