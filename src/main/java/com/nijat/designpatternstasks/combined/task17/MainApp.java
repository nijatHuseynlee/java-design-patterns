package com.nijat.designpatternstasks.combined.task17;

import com.nijat.designpatternstasks.combined.task17.builder.Order;
import com.nijat.designpatternstasks.combined.task17.builder.OrderCustomer;
import com.nijat.designpatternstasks.combined.task17.builder.OrderItem;
import com.nijat.designpatternstasks.combined.task17.chain.*;
import com.nijat.designpatternstasks.combined.task17.decorator.GiftWrapDecorator;
import com.nijat.designpatternstasks.combined.task17.decorator.InsuranceDecorator;
import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;
import com.nijat.designpatternstasks.combined.task17.observer.AnalyticsSystem;
import com.nijat.designpatternstasks.combined.task17.observer.CustomerNotification;
import com.nijat.designpatternstasks.combined.task17.observer.InventorySystem;
import com.nijat.designpatternstasks.combined.task17.observer.OrderSubject;
import com.nijat.designpatternstasks.combined.task17.strategy.FreeShipping;
import com.nijat.designpatternstasks.combined.task17.strategy.WeightBasedShipping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // Setup notification listeners
        OrderSubject orderSubject = new OrderSubject();
        orderSubject.subscribe(new InventorySystem());
        orderSubject.subscribe(new CustomerNotification());
        orderSubject.subscribe(new AnalyticsSystem());

        // Setup validation chain
        OrderValidator validator = createValidationChain();

        // Build an order
        List<OrderItem> items = new ArrayList<>();
        OrderItem laptop = new OrderItem("Laptop", new BigDecimal("999.99"), 2.9);
        OrderItem mouse = new OrderItem("Mouse", new BigDecimal("29.99"), 0.2);
        items.add(laptop);
        items.add(mouse);

        OrderCustomer customer = new OrderCustomer("John Doe", "john@example.com");

        Order order = new Order.Builder(items, customer, "123 Main St, NYC")
                .giftMessage("Happy Birthday!")
                .promoCode("SAVE10")
                .build();

//        System.out.println(order);

        order.setShippingStrategy(new FreeShipping());
//        Double totalWeight = order.calculateTotalWeight();
//        order.setShippingStrategy(new WeightBasedShipping(totalWeight));

        // Add enhancements (decorators)
        OrderComponent enhancedOrder = new GiftWrapDecorator(
                new InsuranceDecorator(order)
        );

        // Validate order
        ValidationResult result = validator.validate(enhancedOrder);
        if (!result.isValid()) {
            System.out.println("Order rejected: " + result.getReason());
            return;
        }

        // Process and notify
        System.out.println("Order Total: $" + enhancedOrder.calculateTotal());
        System.out.println("Description: " + enhancedOrder.getDescription());
        orderSubject.notifyOrderPlaced(enhancedOrder);
    }

    private static OrderValidator createValidationChain() {
        StockValidator stockValidator = new StockValidator();
        PaymentValidator paymentValidator = new PaymentValidator();
        AddressValidator addressValidator = new AddressValidator();

        stockValidator.setNext(paymentValidator);
        paymentValidator.setNext(addressValidator);

        return stockValidator;
    }
}
