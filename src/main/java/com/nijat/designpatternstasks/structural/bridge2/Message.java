package com.nijat.designpatternstasks.structural.bridge2;

public abstract class Message<T> {
    protected final T sender;

    protected Message(T sender) {
        this.sender = sender;
    }

    public abstract void send();
}
