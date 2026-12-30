package org.example.order;

import java.math.BigDecimal;
import java.util.Objects;

public record OrderLine(Product product, int quantity) {
    public OrderLine {
        Objects.requireNonNull(product, "product");
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public BigDecimal subtotal() {
        return product.price().multiply(BigDecimal.valueOf(quantity));
    }
}