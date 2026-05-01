# Task 1: Document Generator System

## Problem Statement

You need to build a **Document Generator System** for an office application that can create different types of documents (PDF, Word, Excel, Text).

## Requirements

1. Each document type has different components:
   - **PDF Documents**: header, body, footer, metadata, compression settings
   - **Word Documents**: header, body, footer, styles, page layout
   - **Excel Documents**: sheets, rows, columns, formulas, formatting
   - **Text Documents**: content, encoding

2. Creating a document is a complex process:
   - Some components are mandatory, others are optional
   - Components must be added in a specific order
   - Each document type has different default configurations
   - Users should be able to customize documents step-by-step

3. The system should:
   - Make it easy to create documents without exposing complex construction logic
   - Allow creating documents with default settings OR custom configurations
   - Support creating multiple similar documents efficiently
   - Keep the code clean and maintainable

## Your Task

1. **Analyze** the problem and identify which creational design pattern(s) would be most appropriate
2. **Design** your solution (think about classes, interfaces, relationships)
3. **Implement** the solution in Java
4. **Create** a demo class that shows your solution working with at least 2 different document types

## Hints

- Think about how complex object creation is
- Consider whether you need step-by-step construction
- Think about whether you need families of related objects
- Consider if objects need to be created from prototypes

## Success Criteria

- Your solution should demonstrate proper use of a creational design pattern
- Code should be clean, well-organized, and follow OOP principles
- The demo should clearly show the benefits of your chosen pattern
- Think about extensibility: how easy would it be to add a new document type?

Good luck! Take your time to think about which pattern fits best before coding.
