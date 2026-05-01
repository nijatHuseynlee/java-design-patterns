package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class SummaryReportVisitor implements ProductVisitor {
    private List<String> reports = new ArrayList<>();

    @Override
    public void visit(Electronics electronics) {
        String data = "category: Electronics";
        reports.add(generateReport(electronics, "Electronics", data));
    }

    @Override
    public void visit(Food food) {
        String data = "expires in: " + food.getExpiryDays() + " days";
        reports.add(generateReport(food, "Food", data));

    }

    @Override
    public void visit(Book book) {
        String data = "author: " + book.getAuthor();
        reports.add(generateReport(book, "Book", data));
    }

    public void printReport() {
        reports.forEach(System.out::println);
    }

    private String generateReport(Product product,  String productType, String additionalData) {
        BigDecimal price = product.getPrice();

        return String.format(
                "%-15s %-20s | %-18s | %-20s",
                "[" + productType + "]",
                product.getName(),
                "price: " + price.setScale(2, RoundingMode.HALF_UP),
                additionalData
        );
    }
}
