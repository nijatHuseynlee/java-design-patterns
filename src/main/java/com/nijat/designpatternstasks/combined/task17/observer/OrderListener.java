package com.nijat.designpatternstasks.combined.task17.observer;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

public interface OrderListener {
    public void notifyListener(OrderComponent orderComponent);
}
