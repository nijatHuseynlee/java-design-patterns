package com.nijat.designpatternstasks.behavioral.command2;

public interface Command {
    void execute();
    void undo();
    String getDescription();
}
