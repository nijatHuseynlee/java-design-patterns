package com.nijat.designpatternstasks.behavioral.memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class EditorHistory {
    private final int maxHistory;
    private int operationCount = 0;
    private final Deque<TextEditor.EditorMemento> undoStack = new ArrayDeque<>();
    private final Deque<TextEditor.EditorMemento> redoStack = new ArrayDeque<>();

    public EditorHistory(int maxHistory) {
        this.maxHistory = maxHistory;
    }

    public int getMaxHistory() {
        return maxHistory;
    }

    public void saveBeforeChange(TextEditor editor) {
        redoStack.clear();
        pushBounded(undoStack, editor.save());
        operationCount++;
        System.out.println("[HISTORY] Saved snapshot #" + operationCount
                + " | undo: " + undoStack.size()
                + ", redo: " + redoStack.size());
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public boolean undo(TextEditor editor) {
        if (!canUndo()) return false;

        pushBounded(redoStack, editor.save());
        editor.restore(undoStack.pop());

        System.out.printf("[UNDO] Restored → \"%s\" (cursor: %d) | undo: %d, redo: %d",
                editor.getContent(), editor.getCursorPosition(), undoStack.size(), redoStack.size());
        System.out.println();
        return true;
    }

    public boolean redo(TextEditor editor) {
        if (!canRedo()) return false;

        pushBounded(undoStack, editor.save());
        editor.restore(redoStack.pop());

        System.out.printf("[REDO] Restored → \"%s\" (cursor: %d) | undo: %d, redo: %d",
                editor.getContent(), editor.getCursorPosition(), undoStack.size(), redoStack.size());
        System.out.println();
        return true;
    }

    public void printReport() {
        System.out.println(
                "=== History Report ==="
                + "\nUndo steps : " + undoStack.size()
                + "\nRedo steps : " + redoStack.size()
                + "\nMax size   : " + maxHistory
        );
    }

    private void pushBounded(Deque<TextEditor.EditorMemento> stack, TextEditor.EditorMemento memento) {
        if (stack.size() == maxHistory) {
            stack.removeLast();
        }
        stack.push(memento);
    }
}
