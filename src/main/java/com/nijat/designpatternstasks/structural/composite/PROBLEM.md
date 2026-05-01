# Task 8: File System Implementation

## Problem Statement

You need to build a **file system** that can represent files and folders. The system must support operations like calculating total size, displaying structure, and searching for items.

## Requirements

### 1. **Two Types of Items:**

**Files:**
- Have a name
- Have a size (in KB)
- Cannot contain other items

**Folders:**
- Have a name
- Can contain files
- Can contain other folders (nested folders)
- Size is the sum of all contents

### 2. **Common Operations:**

Both files and folders must support:
- `getSize()` - Returns size in KB
- `display(indent)` - Prints the structure with indentation
- `search(name)` - Finds an item by name

### 3. **Hierarchical Structure:**

```
MyDocuments/
├── resume.pdf (150 KB)
├── photo.jpg (2048 KB)
├── Projects/
│   ├── project1.txt (50 KB)
│   ├── Code/
│   │   ├── main.java (30 KB)
│   │   └── test.java (20 KB)
│   └── README.md (10 KB)
└── Downloads/
    └── song.mp3 (5120 KB)
```

### 4. **Uniform Treatment:**

The client code should treat files and folders the same way:

```java
// Should work for both files and folders
item.getSize();
item.display(0);
item.search("test.java");
```

### 5. **Recursive Operations:**

For folders:
- `getSize()` should return sum of all nested contents
- `display()` should show entire tree structure
- `search()` should search through all nested items

## Your Task

1. **Analyze** the requirements and identify the appropriate structural pattern
2. **Design** a solution that allows:
   - Files and folders to be treated uniformly
   - Folders to contain files and other folders
   - Operations to work recursively on the tree structure
3. **Implement**:
   - A component interface/abstract class for file system items
   - File class (leaf - cannot contain others)
   - Folder class (container - can contain others)
   - Methods: getSize(), display(), search()
4. **Demonstrate**:
   - Creating a nested folder structure
   - Adding files and folders to folders
   - Calculating total size of folders
   - Displaying the entire tree
   - Searching for items

## Example Usage:

```java
// Create files
File file1 = new File("resume.pdf", 150);
File file2 = new File("photo.jpg", 2048);
File file3 = new File("project1.txt", 50);
File file4 = new File("main.java", 30);
File file5 = new File("test.java", 20);

// Create folders
Folder root = new Folder("MyDocuments");
Folder projects = new Folder("Projects");
Folder code = new Folder("Code");

// Build structure
root.add(file1);
root.add(file2);
root.add(projects);

projects.add(file3);
projects.add(code);

code.add(file4);
code.add(file5);

// Operations work on both files and folders
System.out.println("Total size: " + root.getSize() + " KB");
// Total size: 2298 KB (sum of all nested files)

root.display(0);
// MyDocuments/
//   resume.pdf (150 KB)
//   photo.jpg (2048 KB)
//   Projects/
//     project1.txt (50 KB)
//     Code/
//       main.java (30 KB)
//       test.java (20 KB)

FileSystemItem found = root.search("test.java");
// Returns the test.java file, even though it's deeply nested
```

## Key Challenges:

1. How to make files and folders interchangeable in client code?
2. How to handle the tree structure (folders containing folders)?
3. How to implement recursive operations (size calculation, display, search)?
4. How to avoid type checking (instanceof) in client code?

## Success Criteria:

- Files and folders share a common interface/base class
- Client code treats both uniformly
- Folders can contain both files and other folders
- Operations work recursively through the tree
- Clean demonstration showing nested structure
- No type checking in operations (no instanceof)

## Real-World Applications:

- File systems (this example)
- GUI component hierarchies (containers and widgets)
- Menu systems (menus containing items and submenus)
- Organization charts (employees and departments)
- Scene graphs in graphics (groups and shapes)

Figure out which pattern solves this problem and implement it!
