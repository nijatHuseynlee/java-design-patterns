package com.nijat.designpatternstasks.combined.task17.observer;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public class CustomerNotification implements OrderListener {
    @Override
    public void notifyListener(OrderComponent orderComponent) {
        System.out.println("[CustomerNotification] Sending email to " + orderComponent.getOrder().getCustomer().getEmail() + ": Your order has been placed!");
    }
}
