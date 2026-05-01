package com.nijat.designpatternstasks.behavioral.observer;

import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        // Create stocks
        Stock apple = new Stock("AAPL", new BigDecimal(150));
        Stock google = new Stock("GOOGL", new BigDecimal(2800));

        // Create investors
        Investor john = new IndividualInvestor("John");
        Investor hedge = new InstitutionalInvestor("BlackRock Fund");
        Investor bot = new TradingBot("AutoTrader", new BigDecimal(155));

        // Subscribe to stocks
        apple.subscribe(john);
        apple.subscribe(hedge);
        apple.subscribe(bot);
        google.subscribe(john);

        // Price changes trigger notifications
        apple.setPrice(new BigDecimal("160.0"));
        // Output:
        // [John] AAPL price updated: $150.0 -> $160.0
        // [BlackRock Fund] AAPL price updated: $150.0 -> $160.0 | Volume impact: HIGH
        // [AutoTrader] AAPL at $160.0 - SELL SIGNAL (above threshold $155.0)

        System.out.println();

        apple.setPrice(new BigDecimal("145.0"));
        // Output:
        // [John] AAPL price updated: $160.0 -> $145.0
        // [BlackRock Fund] AAPL price updated: $160.0 -> $145.0 | Volume impact: HIGH
        // [AutoTrader] AAPL at $145.0 - BUY SIGNAL (below threshold $155.0)

        System.out.println();

        // Unsubscribe
        apple.unsubscribe(john);

        apple.setPrice(new BigDecimal("150.0"));
        // John no longer receives notification
        // Only hedge and bot are notified
    }
}
