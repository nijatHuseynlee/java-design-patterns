package com.nijat.designpatternstasks.behavioral.visitor;

import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        Electronics electronics = new Electronics("Laptop", new BigDecimal("1200.00"));
        Food food = new Food("Milk", new BigDecimal("1.50"), 7);
        Book book = new Book("Clean Code", new BigDecimal("45.00"), "Robert C. Martin");

        ProductCatalog productCatalog = new ProductCatalog();
        productCatalog.addProduct(electronics);
        productCatalog.addProduct(food);
        productCatalog.addProduct(book);

        TaxCalculatorVisitor taxCalculatorVisitor = new TaxCalculatorVisitor();
        productCatalog.applyVisitor(taxCalculatorVisitor);

        System.out.println("=== Tax Report ===");
        taxCalculatorVisitor.printReport();

        System.out.println("");

        DiscountVisitor discountVisitor = new DiscountVisitor();
        productCatalog.applyVisitor(discountVisitor);

        System.out.println("=== Discount Report ===");
        discountVisitor.printReport();

        System.out.println("");

        SummaryReportVisitor summaryReportVisitor = new SummaryReportVisitor();
        productCatalog.applyVisitor(summaryReportVisitor);

        System.out.println("=== Product Summary ===");
        summaryReportVisitor.printReport();
    }
}
