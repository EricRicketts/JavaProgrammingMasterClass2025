package org.example.order;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test
    void copiesInputAndDoesNotExposeMutableList() {
        OrderLine line = new OrderLine(new Product("Book", new BigDecimal("10.00")), 2);
        List<OrderLine> input = new ArrayList<>(List.of(line));
        Order order = new Order("A", input);
        input.clear();
        assertEquals(List.of(line), order.lines());
        assertThrows(UnsupportedOperationException.class, () -> order.lines().clear());
        assertEquals(new Order("A", List.of(line)), order);
        assertEquals(new Order("A", List.of(line)).hashCode(), order.hashCode());
    }

    @Test
    void supportsInterchangeablePricing() {
        Order order = new Order("A", List.of(new OrderLine(new Product("Book", new BigDecimal("10.00")), 2)));
        assertEquals(new BigDecimal("20.00"), order.total(new StandardPricing()));
        assertEquals(new BigDecimal("10.000"), order.total(lines -> new StandardPricing().total(lines).multiply(new BigDecimal("0.5"))));
    }

    @Test
    void rejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> new Product("", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Product("Book", BigDecimal.ONE.negate()));
        assertThrows(IllegalArgumentException.class, () -> new OrderLine(new Product("Book", BigDecimal.ONE), 0));
        assertThrows(NullPointerException.class, () -> new Order("A", java.util.Arrays.asList((OrderLine) null)));
    }
}