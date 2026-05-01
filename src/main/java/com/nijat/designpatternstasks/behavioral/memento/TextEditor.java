package com.nijat.designpatternstasks.behavioral.memento;

public class TextEditor {
    private String content = "";
    private int cursorPosition = 0;

    public static class EditorMemento {
        private final String content;
        private final int cursorPosition;

        private EditorMemento(String content, int cursorPosition) {
            this.content = content;
            this.cursorPosition = cursorPosition;
        }
    }

    public void type(String text) {
        content += text;
        cursorPosition = content.length();
        System.out.printf("[EDITOR] Typed %-20s → \"%s\" (cursor: %d)",
                "\"" + text + "\"", content, cursorPosition);
        System.out.println();
    }

    public void delete(int chars) {
        content = content.substring(0, content.length() - chars);
        cursorPosition = content.length();
        System.out.printf("[EDITOR] Deleted %d char         → \"%s\" (cursor: %d)", chars, content, cursorPosition);
        System.out.println();
    }

    public void replace(String oldText, String newText) {
        content = content.replace(oldText, newText);
        cursorPosition = content.length();
        System.out.printf("[EDITOR] Replaced \"%s\" with \"%s\" → \"%s\" (cursor: %d)",
                oldText, newText, content, cursorPosition);
        System.out.println();
    }

    public String getContent() { return content; }
    public int getCursorPosition() { return cursorPosition; }

    public EditorMemento save() {
        return new EditorMemento(content, cursorPosition);
    }

    public void restore(EditorMemento memento) {
        this.content = memento.content;
        this.cursorPosition = memento.cursorPosition;
    }
}
