package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class TaxCalculatorVisitor implements ProductVisitor {
    private final static BigDecimal ELECTRONICS_TAX = new BigDecimal("18.00");
    private final static BigDecimal FOOD_TAX = new BigDecimal("1.00");
    private final static BigDecimal BOOK_TAX = new BigDecimal("0.00");

    private List<String> reports = new ArrayList<>();

    @Override
    public void visit(Electronics electronics) {
        reports.add(generateReport(electronics, ELECTRONICS_TAX, "Electronics"));
    }

    @Override
    public void visit(Food food) {
        reports.add(generateReport(food, FOOD_TAX, "Food"));
    }

    @Override
    public void visit(Book book) {
        reports.add(generateReport(book, BOOK_TAX, "Book"));
    }

    public void printReport() {
        reports.forEach(System.out::println);
    }

    private String generateReport(Product product, BigDecimal taxPercent, String productType) {
        BigDecimal price = product.getPrice();
        BigDecimal tax = price.multiply(taxPercent).divide(new BigDecimal("100"));
        BigDecimal priceWithTax = price.add(tax);

        return String.format(
                "%-15s %-20s %-18s %-20s %-18s",
                "[" + productType + "]",
                product.getName(),
                "price: " + price.setScale(2, RoundingMode.HALF_UP),
                "tax (" + taxPercent.setScale(0, RoundingMode.HALF_UP) + "%): "
                        + tax.setScale(2, RoundingMode.HALF_UP),
                "total: " + priceWithTax.setScale(2, RoundingMode.HALF_UP)
        );
    }
}
