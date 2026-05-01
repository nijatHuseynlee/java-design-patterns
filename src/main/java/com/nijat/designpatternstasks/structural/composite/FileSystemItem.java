package com.nijat.designpatternstasks.structural.composite;

public interface FileSystemItem {
    public String getName();

    public long getSize();

    public void display(int indent);

    public FileSystemItem search(String name);
}
