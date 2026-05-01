package com.nijat.designpatternstasks.behavioral.command2;

import java.util.ArrayList;
import java.util.List;

public class OrderHistory {
    private final String table;
    private final List<Command> orders;

    public OrderHistory(String table, List<Command> orders) {
        this.table = table;
        this.orders = orders;
    }

    public String getTable() {
        return table;
    }

    public List<Command> getOrders() {
        return orders;
    }
}
