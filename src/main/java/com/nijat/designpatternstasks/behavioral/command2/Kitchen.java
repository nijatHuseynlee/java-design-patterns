package com.nijat.designpatternstasks.behavioral.command2;

public class Kitchen {
    public void prepareDish(String dish) {
        System.out.println("[KITCHEN] Preparing: " + dish);
    }

    public void cancelDish(String dish) {
        System.out.println("[KITCHEN] Cancelling: " + dish);
    }
}
