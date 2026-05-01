package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class DiscountVisitor implements ProductVisitor {
    private final static BigDecimal ELECTRONICS_DISCOUNT = new BigDecimal("10");
    private final static BigDecimal FOOD_DISCOUNT = new BigDecimal("5");
    private final static BigDecimal BOOK_DISCOUNT = new BigDecimal("15");

    private List<String> reports = new ArrayList<>();

    @Override
    public void visit(Electronics electronics) {
        reports.add(generateReport(electronics, ELECTRONICS_DISCOUNT, "Electronics"));
    }

    @Override
    public void visit(Food food) {
        reports.add(generateReport(food, FOOD_DISCOUNT, "Food"));
    }

    @Override
    public void visit(Book book) {
        reports.add(generateReport(book, BOOK_DISCOUNT, "Book"));
    }

    public void printReport() {
        reports.forEach(System.out::println);
    }

    private String generateReport(Product product, BigDecimal discountPercent, String productType) {
        BigDecimal price = product.getPrice();
        BigDecimal discount = price.multiply(discountPercent).divide(new BigDecimal("100"));
        BigDecimal finalPrice = price.subtract(discount);

        return String.format(
                "%-15s %-20s %-18s %-22s %-18s",
                "[" + productType + "]",
                product.getName(),
                "price: " + price.setScale(2, RoundingMode.HALF_UP),
                "discount (" + discountPercent.setScale(0, RoundingMode.HALF_UP) + "%): "
                        + discount.setScale(2, RoundingMode.HALF_UP),
                "final: " + finalPrice.setScale(2, RoundingMode.HALF_UP)
        );
    }
}
