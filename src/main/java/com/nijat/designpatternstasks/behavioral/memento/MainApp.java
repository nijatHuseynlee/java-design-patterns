package com.nijat.designpatternstasks.behavioral.memento;

public class MainApp {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        EditorHistory history = new EditorHistory(5);
        System.out.println("=== Text Editor Started (max history: " + history.getMaxHistory() + ") ===");

        history.saveBeforeChange(editor);
        editor.type("Hello");
        System.out.println();

        history.saveBeforeChange(editor);
        editor.type(", World");
        System.out.println();

        history.saveBeforeChange(editor);
        editor.type("!");
        System.out.println();

        history.saveBeforeChange(editor);
        editor.delete(1);
        System.out.println();

        history.undo(editor);
        history.undo(editor);
        history.undo(editor);
        System.out.println();

        history.printReport();
        System.out.println();

        history.redo(editor);
        System.out.println();

        history.saveBeforeChange(editor);
        editor.type(" Goodbye");
        System.out.println();

        history.undo(editor);
        System.out.println();

        System.out.println("=== Final State ===");
        System.out.println("Content         : \"" + editor.getContent() + "\"");
        System.out.println("Cursor position : " + editor.getCursorPosition());
    }
}
