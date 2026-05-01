package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Stock {
    private List<Investor> subscribers = new ArrayList<>();
    private String name;
    private BigDecimal price;

    public Stock(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public void subscribe(Investor investor) {
        this.subscribers.add(investor);
    }

    public void unsubscribe(Investor investor) {
        this.subscribers.remove(investor);
    }

    public void setPrice(BigDecimal price) {
        if(this.price.equals(price)) {
            return;
        }

        this.notifyInvestors(this.price, price);

        this.price = price;
    }

    public void notifyInvestors(BigDecimal oldPrice, BigDecimal newPrice) {
        for(Investor investor: subscribers) {
            investor.notifyInvestor(name, oldPrice, newPrice);
        }
    }
}
