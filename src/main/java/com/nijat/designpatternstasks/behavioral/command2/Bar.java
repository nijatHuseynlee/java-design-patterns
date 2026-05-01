package com.nijat.designpatternstasks.behavioral.command2;

public class Bar {
    public void prepareDrink(String drink) {
        System.out.println("[BAR] Preparing: " + drink);
    }

    public void cancelDrink(String drink) {
        System.out.println("[BAR] Cancelling: " + drink);
    }
}
