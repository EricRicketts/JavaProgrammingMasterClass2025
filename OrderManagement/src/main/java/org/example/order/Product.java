package org.example.order;

import java.math.BigDecimal;
import java.util.Objects;

public record Product(String name, BigDecimal price) {
    public Product {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(price, "price");
        if (name.isBlank() || price.signum() < 0) {
            throw new IllegalArgumentException("Product needs a name and a non-negative price");
        }
    }
}