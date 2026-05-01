package com.nijat.designpatternstasks.behavioral.visitor;

public interface ProductVisitor {
    void visit(Electronics electronics);
    void visit(Food food);
    void visit(Book book);
}
