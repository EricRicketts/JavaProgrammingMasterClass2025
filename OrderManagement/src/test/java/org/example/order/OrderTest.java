package org.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private List<OrderLine> orderLines;
    private OrderLine firstOrderLine, secondOrderLine, thirdOrderLine;
    private Order order;

    @BeforeEach
    public void setUp() {
        firstOrderLine =
            new OrderLine(
                new Product("Book", new BigDecimal("14.56")),
                2);
        secondOrderLine =
            new OrderLine(
                new Product("Star Wars Legos", new BigDecimal("21.50")),
                3);
        thirdOrderLine =
            new OrderLine(
                new Product("Tool Chest", new BigDecimal("75.43")),
                1);
        orderLines = List.of(firstOrderLine, secondOrderLine, thirdOrderLine);
        order = new Order("AGU123", orderLines);
    }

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

    @Nested
    @DisplayName("test order constructor checks")
    class TestOrderConstructorChecks {

        @Test
        public void testNullIdCheckForOrder() {
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Order(null, List.of(firstOrderLine, secondOrderLine))
            );
            assertEquals("id", exception.getMessage());
        }

        @Test
        public void testBlankIdCheckForOrder() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Order("", List.of(firstOrderLine, secondOrderLine))
            );
            assertEquals("Order ID must not be blank", exception.getMessage());
        }

        @Test
        public void testNullOrderLineCheckForOrder() {
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Order("A", java.util.Arrays.asList((OrderLine) null))
            );
            assertNull(exception.getMessage());
        }
    }

    @Nested
    @DisplayName("test Order getters")
    class TestOrderGetters {

        @Test
        public void testOrderIdGetter() {
            assertEquals("AGU123", order.id());
        }

        @Test
        public void testOrderLinesGetter() {
            List<OrderLine> expectedLines = List.of(firstOrderLine, secondOrderLine, thirdOrderLine);
            assertEquals(expectedLines, order.lines());
        }
    }
}