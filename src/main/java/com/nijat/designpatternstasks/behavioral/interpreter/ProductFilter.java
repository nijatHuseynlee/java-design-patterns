package com.nijat.designpatternstasks.behavioral.interpreter;

import java.util.List;
import java.util.stream.Collectors;

public class ProductFilter {
    public List<Product> filter(List<Product> products, Expression expression) {
        return products.stream()
                .filter(expression::interpret)
                .collect(Collectors.toList());
    }
}
