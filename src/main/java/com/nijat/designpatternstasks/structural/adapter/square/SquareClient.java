package com.nijat.designpatternstasks.structural.adapter.square;

import java.util.Random;

public class SquareClient {
    private Long receiptId;

    public boolean pay(int cents, String accountId) {
        System.out.println("[SquareClient] successfull payment. Account: " + accountId + ", cents: " + cents);

        receiptId = new Random().nextLong(1, 1000000);

        return true;
    }

    public long getReceiptId() {
        return receiptId;
    }
}
