package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;

public class Book implements Product {
    private String name;
    private BigDecimal price;
    private String author;

    public Book(String name, BigDecimal price, String author) {
        this.name = name;
        this.price = price;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public void accept(ProductVisitor visitor) {
        visitor.visit(this);
    }
}
