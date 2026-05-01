package com.nijat.designpatternstasks.structural.composite;

public class MainApp {
    public static void main(String[] args) {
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


        System.out.println();

        FileSystemItem found = root.search("test.java");
        // Returns the test.java file, even though it's deeply nested

        if(found != null) {
            System.out.println("Found item: ");
            found.display(0);
        }

    }
}
