package org.example.order;

import java.math.BigDecimal;
import java.util.List;

@FunctionalInterface
public interface PricingStrategy {
    BigDecimal total(List<OrderLine> lines);
}