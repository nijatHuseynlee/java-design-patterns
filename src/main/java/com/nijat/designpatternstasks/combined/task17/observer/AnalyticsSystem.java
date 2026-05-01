package com.nijat.designpatternstasks.combined.task17.observer;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public class AnalyticsSystem implements OrderListener {
    @Override
    public void notifyListener(OrderComponent orderComponent) {
        System.out.println("[AnalyticsSystem] Recording order: " + orderComponent.calculateTotal());
    }
}
