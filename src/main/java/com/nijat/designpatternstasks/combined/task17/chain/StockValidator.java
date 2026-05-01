package com.nijat.designpatternstasks.combined.task17.chain;

import com.nijat.designpatternstasks.combined.task17.builder.OrderItem;
import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;

import java.util.List;
import java.util.stream.Collectors;

public class StockValidator extends AbstractValidatorHandler {
    @Override
    public ValidationResult validate(OrderComponent orderComponent) {
        List<OrderItem> itemsOutOfStock = orderComponent
                .getOrder().getItems().stream()
                .filter(orderItem -> orderItem.getStockCount() == 0)
                .toList();

        if(!itemsOutOfStock.isEmpty()) {
            String names = itemsOutOfStock.stream().map(OrderItem::getTitle)
                    .collect(Collectors.joining(", "));

            return new ValidationResult(false, "Out of stock items found: " + names);
        }

        if(next != null) {
            return next.validate(orderComponent);
        }

        return new ValidationResult(true, "[StockValidator] success validation");
    }
}
