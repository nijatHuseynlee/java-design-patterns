package com.nijat.designpatternstasks.creational.builder;

public abstract class Document {
    protected final DocumentType documentType;

    protected Document(DocumentType documentType) {
        this.documentType = documentType;
    }

    public abstract void display();
}