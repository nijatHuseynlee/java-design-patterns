package com.nijat.designpatternstasks.structural.composite;

import java.util.ArrayList;

public class Folder implements FileSystemItem {
    private final String name;
    private ArrayList<FileSystemItem> items = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemItem item) {
        items.add(item);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        long size = 0;

        for (FileSystemItem item: items) {
            size += item.getSize();
        }

        return size;
    }

    @Override
    public void display(int indent) {
        for (int i = 0; i < indent; i++) {
            System.out.print(" ");
        }

        System.out.println(name + "/");

        for (FileSystemItem item: items) {
            item.display(indent + 1);
        }
    }

    @Override
    public FileSystemItem search(String name) {

        if(this.name.equals(name)) {
            return this;
        }

        for(FileSystemItem item: items) {
            FileSystemItem found = item.search(name);

            if(found != null) {
                return found;
            }
        }

        return null;
    }
}
