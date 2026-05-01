package com.nijat.designpatternstasks.combined.task17.decorator;

import com.nijat.designpatternstasks.combined.task17.builder.Order;

import java.math.BigDecimal;

public interface OrderComponent {
    public BigDecimal calculateTotal();

    public String getDescription();

    public Order getOrder();
}
