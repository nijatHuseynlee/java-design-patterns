package com.nijat.designpatternstasks.behavioral.command2;

import java.util.ArrayList;
import java.util.List;

public class HistoryRegistry {
    private static List<OrderHistory> history = new ArrayList<>();

    public static void register(OrderHistory orderHistory) {
        history.add(orderHistory);
    }

    public static void printHistory() {
        System.out.println("=== Order History ===");

        for(OrderHistory history : history) {
            System.out.println(history.getTable() + ":");
            for(int i = 0; i < history.getOrders().size(); i++) {
                System.out.println("   " + (i + 1) + ". " + history.getOrders().get(i).getDescription());
            }
        }
    }
}
