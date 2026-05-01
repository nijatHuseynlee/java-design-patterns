package com.nijat.designpatternstasks.behavioral.strategy;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private Discount discount;
    private List<CartItem> items = new ArrayList<>();

    public void addItem(String name, Double price) {
        CartItem item = new CartItem(name, price);

        items.add(item);
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    public Double calculateTotal() {
        Double totalPrice = items.stream().mapToDouble(CartItem::getPrice).sum();

        if(discount == null) {
            return totalPrice;
        }

        return discount.setDiscount(totalPrice);
    }
}
