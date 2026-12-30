package org.example.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public record Order(String id, List<OrderLine> lines) {
    public Order {
        Objects.requireNonNull(id, "id");
        if (id.isBlank()) {
            throw new IllegalArgumentException("Order ID must not be blank");
        }
        lines = List.copyOf(lines);
    }

    public BigDecimal total(PricingStrategy pricing) {
        return Objects.requireNonNull(pricing, "pricing").total(lines);
    }
}