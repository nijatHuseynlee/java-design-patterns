package com.nijat.designpatternstasks.structural.composite;

public class File implements FileSystemItem {
    private final String name;
    private final long size;

    public File(String name, long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void display(int indent) {
        for (int i = 0; i < indent; i++) {
            System.out.print(" ");
        }
        System.out.println(name + " (" + getSize() + " KB)");
    }

    @Override
    public FileSystemItem search(String name) {
        if(this.name.equals(name)) {
            return this;
        }

        return null;
    }
}
