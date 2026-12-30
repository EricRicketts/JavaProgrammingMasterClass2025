package org.example.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class OrderSummary {
    private OrderSummary() {
    }

    public static BigDecimal totalRevenue(List<Order> orders) {
        return orders.stream().map(order -> order.total(new StandardPricing()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public static Map<String, BigDecimal> revenueByProduct(List<Order> orders) {
        return orders.stream().flatMap(order -> order.lines().stream())
                .collect(Collectors.groupingBy(line -> line.product().name(),
                        Collectors.reducing(BigDecimal.ZERO, OrderLine::subtotal, BigDecimal::add)));
    }
}