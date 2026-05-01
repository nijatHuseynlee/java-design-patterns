package com.nijat.designpatternstasks.combined.task17.observer;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

import java.util.ArrayList;
import java.util.List;

public class OrderSubject {
    private final List<OrderListener> listeners = new ArrayList<>();

    public void subscribe(OrderListener listener) {
        listeners.add(listener);
    }

    public void unsubscribe(OrderListener listener) {
        listeners.remove(listener);
    }

    public void notifyOrderPlaced(OrderComponent orderComponent) {
        for(OrderListener listener: listeners) {
            listener.notifyListener(orderComponent);
        }
    }
}
