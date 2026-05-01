package com.nijat.designpatternstasks.combined.task17.builder;

import java.math.BigDecimal;
import java.util.Random;

public class OrderItem {
    private final String title;
    private final BigDecimal price;
    private final Double weight;
    private final int stockCount;

    public OrderItem(String title, BigDecimal price, Double weight) {
        this.title = title;
        this.price = price;
        this.weight = weight;
        this.stockCount = new Random().nextInt(0, 5);
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Double getWeight() {
        return weight;
    }

    public int getStockCount() {
        return stockCount;
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "title='" + title + '\'' +
                ", price=" + price +
                ", weight=" + weight +
                '}';
    }
}
