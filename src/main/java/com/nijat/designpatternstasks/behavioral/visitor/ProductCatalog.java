package com.nijat.designpatternstasks.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

public class ProductCatalog {
    private List<Product> products;

    public ProductCatalog() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void applyVisitor(ProductVisitor visitor) {
        for(Product product : products) {
            product.accept(visitor);
        }
    }
}
