package org.example.order;

import java.math.BigDecimal;
import java.util.List;

public final class StandardPricing implements PricingStrategy {
    @Override
    public BigDecimal total(List<OrderLine> lines) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderLine line : lines) {
            total = total.add(line.subtotal());
        }
        return total;
    }
}