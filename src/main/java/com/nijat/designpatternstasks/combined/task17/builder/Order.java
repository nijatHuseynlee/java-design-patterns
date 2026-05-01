package com.nijat.designpatternstasks.combined.task17.builder;

import com.nijat.designpatternstasks.combined.task17.decorator.OrderComponent;
import com.nijat.designpatternstasks.combined.task17.strategy.Shipping;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Order implements OrderComponent {
    private final List<OrderItem> items;
    private final OrderCustomer customer;
    private final String shippingAdress;
    private final String billingAddress;
    private final String giftMessage;
    private final String promoCode;
    private final String paymentMethod;

    private Shipping shippingStrategy;

    private Order(Builder builder) {
        this.items = builder.getItems();
        this.customer = builder.getCustomer();
        this.shippingAdress = builder.getShippingAdress();
        this.billingAddress = builder.getBillingAddress() != null ? builder.getBillingAddress() : builder.getShippingAdress();
        this.giftMessage = builder.getGiftMessage();
        this.promoCode = builder.getPromoCode();
        this.paymentMethod = "apple_pay";
    }

    public static class Builder {
        private final List<OrderItem> items;
        private OrderCustomer customer;
        private String shippingAdress;
        private String billingAddress;
        private String giftMessage;
        private String promoCode;

        public Builder(List<OrderItem> items, OrderCustomer customer, String shippingAdress) {
            this.items = new ArrayList<>(items);
            this.customer = customer;
            this.shippingAdress = shippingAdress;
        }

        public Builder addItem(OrderItem item) {
            this.items.add(item);

            return this;
        }

        public Builder removeItem(OrderItem item) {
            this.items.remove(item);

            return this;
        }

        public Builder customer(OrderCustomer customer) {
            this.customer = customer;

            return this;
        }

        public Builder shippingAddress(String address) {
            this.shippingAdress = address;

            return this;
        }

        public Builder billingAddress(String address) {
            this.billingAddress = address;

            return this;
        }

        public Builder giftMessage(String giftMessage) {
            this.giftMessage = giftMessage;

            return this;
        }

        public Builder promoCode(String promoCode) {
            this.promoCode = promoCode;

            return this;
        }

        public List<OrderItem> getItems() {
            return items;
        }

        public OrderCustomer getCustomer() {
            return customer;
        }

        public String getShippingAdress() {
            return shippingAdress;
        }

        public String getBillingAddress() {
            return billingAddress;
        }

        public String getGiftMessage() {
            return giftMessage;
        }

        public String getPromoCode() {
            return promoCode;
        }

        public Order build() {
            return new Order(this);
        }
    }

    public void setShippingStrategy(Shipping shippingStrategy) {
        this.shippingStrategy = shippingStrategy;
    }

    @Override
    public BigDecimal calculateTotal() {
        BigDecimal totalItemsPrice = items.stream().map(OrderItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if(this.shippingStrategy != null) {
            totalItemsPrice = totalItemsPrice.add(this.shippingStrategy.calculateShippingPrice());
        }

        return totalItemsPrice;
    }

    public Double calculateTotalWeight() {
        return items.stream().mapToDouble(OrderItem::getWeight).sum();
    }

    public OrderCustomer getCustomer() {
        return this.customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public String getOrderItemNames() {
        return items.stream().map(OrderItem::getTitle)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String getDescription() {
        return "Order for " + customer.getName() + ": " + getOrderItemNames();
    }

    public String getShippingAdress() {
        return shippingAdress;
    }

    @Override
    public Order getOrder() {
        return this;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String toString() {
        return "Order{" +
                "items=" + items +
                ", customer=" + customer +
                ", shippingAdress='" + shippingAdress + '\'' +
                ", billingAddress='" + billingAddress + '\'' +
                ", giftMessage='" + giftMessage + '\'' +
                ", promoCode='" + promoCode + '\'' +
                '}';
    }
}
