package com.nijat.designpatternstasks.behavioral.command;

public interface Command {
    void execute();
    void undo();
    String getDescription();
}
