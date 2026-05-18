package com.nijat.designpatternstasks.behavioral.interpreter;

import com.nijat.designpatternstasks.behavioral.interpreter.expressions.CategoryExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.expressions.InStockExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.expressions.MaxPriceExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.expressions.MinRatingExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.operators.AndExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.operators.NotExpression;
import com.nijat.designpatternstasks.behavioral.interpreter.operators.OrExpression;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== Product Catalog ===");

        Product laptop = new Product("Laptop", "Electronics", 1200.00d, 4.5d, true);
        Product phone = new Product("Phone", "Electronics", 800.00d, 4.2d, true);
        Product headphones = new Product("Headphones", "Electronics", 150.00d, 3.8d, false);
        Product deskChair = new Product("Desk Chair", "Furniture", 350.00d, 4.7d, true);
        Product bookshelf = new Product("Bookshelf", "Furniture", 200.00d, 4.0d, false);
        Product javabook = new Product("Java Book", "Books", 45.00d, 4.9d, true);
        Product designbook = new Product("Design Book", "Books", 55.00d, 4.6d, true);

        List<Product> products = List.of(laptop, phone, headphones, deskChair, bookshelf, javabook, designbook);

        for (Product product : products) {
            System.out.println(product);
        }

        ProductFilter productFilter = new ProductFilter();

        System.out.println();

        System.out.println("--- Query 1: Electronics AND in stock ---");
        Expression categoryExpression1 = new CategoryExpression("Electronics");
        Expression inStockExpression1 = new InStockExpression();
        Expression andExpression1 = new AndExpression(categoryExpression1, inStockExpression1);

        System.out.println("Expression: " + andExpression1);

        List<Product> filteredProducts = productFilter.filter(products, andExpression1);

        for (Product product : filteredProducts) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println("--- Query 2: price <= 200 AND rating >= 4.5 ---");
        Expression maxPriceExpression2 = new MaxPriceExpression(200.0d);
        Expression minRatingExpression2 = new MinRatingExpression(4.5d);
        Expression andExpression2 = new AndExpression(maxPriceExpression2, minRatingExpression2);

        System.out.println("Expression: " + andExpression2);

        List<Product> filteredProducts2 = productFilter.filter(products, andExpression2);
        for (Product product : filteredProducts2) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println("--- Query 3: Furniture OR Books ---");
        Expression categoryExpression3Furniture = new CategoryExpression("Furniture");
        Expression categoryExpression3Book = new CategoryExpression("Books");
        Expression orExpression3 = new OrExpression(categoryExpression3Furniture, categoryExpression3Book);

        System.out.println("Expression: " + orExpression3);

        List<Product> filteredProducts3 = productFilter.filter(products, orExpression3);
        for (Product product : filteredProducts3) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println("--- Query 4: NOT Electronics AND in stock ---");
        Expression categoryExpression4 = new  CategoryExpression("Electronics");
        Expression inStockExpression4 = new InStockExpression();
        Expression notExpression4 = new NotExpression(categoryExpression4);
        Expression andExpression4 = new AndExpression(notExpression4, inStockExpression4);

        System.out.println("Expression: " + andExpression4);

        List<Product> filteredProducts4 = productFilter.filter(products, andExpression4);
        for (Product product : filteredProducts4) {
            System.out.println(product);
        }

        System.out.println();
        System.out.println("--- Query 5: (Electronics AND in stock) OR (Books AND rating >= 4.5) ---");
        Expression categoryExpression5Electronics = new CategoryExpression("Electronics");
        Expression inStockExpression5 = new InStockExpression();
        Expression categoryExpression5Books = new CategoryExpression("Books");
        Expression minRatingExpression5 = new MinRatingExpression(4.5d);
        Expression andExpression5 = new AndExpression(categoryExpression5Electronics, inStockExpression5);
        Expression andExpression5_1 = new AndExpression(categoryExpression5Books, minRatingExpression5);
        Expression orExpression5 = new OrExpression(andExpression5, andExpression5_1);

        System.out.println("Expression: " + orExpression5);

        List<Product> filteredProducts5 = productFilter.filter(products, orExpression5);
        for (Product product : filteredProducts5) {
            System.out.println(product);
        }
    }
}
