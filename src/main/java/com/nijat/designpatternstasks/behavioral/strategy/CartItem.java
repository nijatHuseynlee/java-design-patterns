package com.nijat.designpatternstasks.behavioral.strategy;

public class CartItem {
    private String name;
    private Double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public CartItem(String name, Double price) {
        this.name = name;
        this.price = price;
    }
}
