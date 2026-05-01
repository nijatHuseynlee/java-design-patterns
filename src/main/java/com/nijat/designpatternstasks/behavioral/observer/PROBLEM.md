# Task 14: Stock Price Alert System

## Problem

You are building a stock trading platform. Multiple investors want to be notified when stock prices change. Currently, each investor has to manually poll for price updates, causing:

```java
// Current problematic approach
public class StockMarket {
    private Map<String, Double> stockPrices = new HashMap<>();

    public void updatePrice(String symbol, double price) {
        stockPrices.put(symbol, price);

        // Tightly coupled notifications - violates Open/Closed principle
        emailService.sendPriceUpdate(symbol, price);
        mobileApp.pushNotification(symbol, price);
        tradingBot.checkAndTrade(symbol, price);
        dashboard.refreshDisplay(symbol, price);
        // Adding new subscriber = modifying this class!
    }
}
```

**Problems:**
- StockMarket is tightly coupled to all subscribers
- Adding/removing subscribers requires code changes
- Cannot subscribe/unsubscribe at runtime
- Hard to test in isolation

## Requirements

Design a stock price notification system where:

1. **Stock (Subject)**: Maintains price and notifies all registered investors when price changes
2. **Investors (Observers)**: Register interest in stocks and receive automatic notifications
3. Investors can subscribe/unsubscribe at runtime
4. Multiple investors can watch the same stock
5. One investor can watch multiple stocks
6. Adding new investor types requires NO changes to Stock class

## Expected Components

- `Stock`: The subject that holds price and manages observers
- `Investor` (interface): Observer that receives price updates
- `IndividualInvestor`: Logs price changes to console
- `InstitutionalInvestor`: Logs with trading volume analysis
- `TradingBot`: Automatically suggests BUY/SELL based on price threshold

## Expected Usage

```java
// Create stocks
Stock apple = new Stock("AAPL", 150.0);
Stock google = new Stock("GOOGL", 2800.0);

// Create investors
Investor john = new IndividualInvestor("John");
Investor hedge = new InstitutionalInvestor("BlackRock Fund");
Investor bot = new TradingBot("AutoTrader", 155.0); // buy threshold

// Subscribe to stocks
apple.subscribe(john);
apple.subscribe(hedge);
apple.subscribe(bot);
google.subscribe(john);

// Price changes trigger notifications
apple.setPrice(160.0);
// Output:
// [John] AAPL price updated: $150.0 -> $160.0
// [BlackRock Fund] AAPL price updated: $150.0 -> $160.0 | Volume impact: HIGH
// [AutoTrader] AAPL at $160.0 - SELL SIGNAL (above threshold $155.0)

apple.setPrice(145.0);
// Output:
// [John] AAPL price updated: $160.0 -> $145.0
// [BlackRock Fund] AAPL price updated: $160.0 -> $145.0 | Volume impact: HIGH
// [AutoTrader] AAPL at $145.0 - BUY SIGNAL (below threshold $155.0)

// Unsubscribe
apple.unsubscribe(john);

apple.setPrice(150.0);
// John no longer receives notification
// Only hedge and bot are notified
```

## Constraints

- Observers must be loosely coupled to Subject
- Subject should not know concrete observer types
- Support runtime subscribe/unsubscribe
- Price change percentage > 5% = HIGH volume impact, otherwise LOW

## Hints

None - identify the appropriate behavioral pattern yourself.
