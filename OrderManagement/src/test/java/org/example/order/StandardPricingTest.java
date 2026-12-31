package org.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StandardPricingTest {

    private StandardPricing standardPricing;
    private List<OrderLine> lines;

    @BeforeEach
    public void setUp() {
        standardPricing = new StandardPricing();
        lines = List.of(
            new OrderLine(
                new Product("Book", new BigDecimal("12.34")),
                2),
            new OrderLine(
                new Product("E-Reader", new BigDecimal("41.45")),
                1),
            new OrderLine(
                new Product("Tool Set", new BigDecimal("86.36")),
                1)
        );
    }

    @Nested
    @DisplayName("test total method on StandardPricing class")
    class TestTotalMethodOnStandardPricingClass {

        @Test
        public void testTotalMethodOnStandardPricingClass() {
            BigDecimal expectedTotal = new BigDecimal("12.34")
                .multiply(BigDecimal.valueOf(2))
                .add(new BigDecimal("41.45"))
                .add(new BigDecimal("86.36"));

            assertEquals(expectedTotal, standardPricing.total(lines));
        }
    }
}
