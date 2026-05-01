package com.nijat.designpatternstasks.behavioral.strategy;

public class MainApp {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop", 1000d);
        cart.addItem("Mouse", 50d);

        // Apply percentage discount
        cart.setDiscount(new PercentageDiscountStrategy(10d));
        System.out.println("Total: $" + cart.calculateTotal());
        // Total: $945 (10% off)

        // Change to fixed discount at runtime
        cart.setDiscount(new FixedAmountDiscountStrategy(100d));
        System.out.println("Total: $" + cart.calculateTotal());
        // Total: $950 ($100 off)

        // Change to BOGO
        cart.setDiscount(new BuyOneGetOneFreeStrategy());
        System.out.println("Total: $" + cart.calculateTotal());
        // Total: $525 (50% off)

        // No discount
        cart.setDiscount(new NoDiscountStrategy());
        System.out.println("Total: $" + cart.calculateTotal());
        // Total: $1050 (original price)
    }
}
