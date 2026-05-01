package com.nijat.designpatternstasks.combined.task17.observer;

import com.nijat.designpatternstasks.combined.task17.builder.Order;
import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public class InventorySystem implements OrderListener {
    @Override
    public void notifyListener(OrderComponent orderComponent) {
        Order order = orderComponent.getOrder();

        System.out.println("Reducing stock for: " + order.getOrderItemNames());
    }
}
