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

    private List<OrderLine> orderLines, input;
    private OrderLine firstOrderLine, secondOrderLine, thirdOrderLine, newOrderLine;
    private Order order;

    @BeforeEach
    public void setUp() {
        firstOrderLine =
            new OrderLine(
                new Product("Book", new BigDecimal("10.00")),
                2);
        secondOrderLine =
            new OrderLine(
                new Product("Star Wars Legos", new BigDecimal("21.50")),
                3);
        thirdOrderLine =
            new OrderLine(
                new Product("Tool Chest", new BigDecimal("75.43")),
                1);
        newOrderLine = new OrderLine(
            new Product("T-Shirt", new BigDecimal("10.56")),
            3);
        input = new ArrayList<>(List.of(firstOrderLine, secondOrderLine, thirdOrderLine));
        orderLines = List.of(firstOrderLine, secondOrderLine, thirdOrderLine);
        order = new Order("AGU123", input);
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

    @Nested
    @DisplayName("test contents of Order lines")
    class TestContentsOfOrderLinesField {

        @Test
        public void testVerifyOrderListContent() {
            assertEquals(3, input.size());
            assertEquals(3, order.lines().size());
            assertEquals(
                new OrderLine(new Product("Book", new BigDecimal("10.00")), 2),
                order.lines().getFirst()
            );
            assertEquals(
                new OrderLine(new Product("Star Wars Legos", new BigDecimal("21.50")), 3),
                order.lines().get(1)
            );
            assertEquals(
                new OrderLine(new Product("Tool Chest", new BigDecimal("75.43")), 1),
                order.lines().get(2)
            );
        }

        @Test
        public void testChangesToSourceListDoNotChangeOrderList() {
            assertEquals(3, input.size());
            assertEquals(3, order.lines().size());

            OrderLine anotherOrderLine = new OrderLine(
                new Product("Tool Chest", new BigDecimal("34.45")), 1
            );

            // Updating the original list backing the lines field in the Order object does not
            // change the content of the list in the Order object.  copyOf returns an
            // unmodifiable list which is used to initialize the lines field in the Order object.
            input.add(anotherOrderLine);
            assertEquals(4, input.size());
            assertEquals(3, order.lines().size());

            // Clearing the original list does not update the lines field of the Order object.
            input.clear();
            assertEquals(0, input.size());
            assertEquals(3, order.lines().size());
            assertEquals(orderLines, order.lines());
            // Cannot clear the lines in the Order object.
            assertThrows(UnsupportedOperationException.class, () -> order.lines().clear());
            // Equal Orders match by content.
            assertEquals(new Order("AGU123", orderLines), order);
            // Equal Orders have matching hash codes.
            assertEquals(new Order("AGU123", orderLines).hashCode(), order.hashCode());
        }
    }

    @Nested
    @DisplayName("test changes to original list do not change Order list")
    class TestChangesToOriginalListDoNotChangeOrderList {

        @Test
        public void testAddingAnElementToTheOriginalListDoesNotChangeTheOrderList() {
            assertEquals(3, input.size());
            assertEquals(3, order.lines().size());

            OrderLine anotherOrderLine = new OrderLine(
                new Product("Tool Chest", new BigDecimal("34.45")), 1
            );

            // Updating the original list backing the lines field in the Order object does not
            // change the content of the list in the Order object.  copyOf returns an
            // unmodifiable list which is used to initialize the lines field in the Order object.
            input.add(anotherOrderLine);
            assertEquals(4, input.size());
            assertEquals(3, order.lines().size());
        }

        @Test
        public void testSubtractingAnElementToTheOriginalListDoesNotChangeTheOrderList() {
            assertEquals(3, input.size());
            assertEquals(3, order.lines().size());

            input.remove(0);
            // Updating the original list backing the lines field in the Order object does not
            // change the content of the list in the Order object.  copyOf returns an
            // unmodifiable list which is used to initialize the lines field in the Order object.
            assertEquals(2, input.size());
            assertEquals(3, order.lines().size());
        }

        @Test
        public void testClearingTheOriginalListDoesNotChangeTheOrderList() {
            input.clear();
            assertEquals(0, input.size());
            assertEquals(3, order.lines().size());
            assertEquals(orderLines, order.lines());
        }
    }

    @Nested
    @DisplayName("test list equality and Order list alterations")
    class TestListEqualityAndOrderListAlterations {

        @Test
        public void testListEqualityIsByListContent() {
            // Equal Orders match by content.
            assertEquals(new Order("AGU123", orderLines), order);
            // Equal Orders have matching hash codes.
            assertEquals(new Order("AGU123", orderLines).hashCode(), order.hashCode());
        }

        @Test
        public void testCannotClearOrderList() {
            assertThrows(UnsupportedOperationException.class, () -> order.lines().clear());
        }

        @Test
        public void testCannotAddAnElementToOrderList() {
            assertThrows(UnsupportedOperationException.class, () -> order.lines().add(newOrderLine));
        }

        @Test
        public void testCannotRemoveAnElementFromOrderList() {
            assertThrows(UnsupportedOperationException.class, () -> order.lines().remove(0));
        }

        @Test
        public void testCannotAlterAnElementFromOrderList() {
            assertThrows(UnsupportedOperationException.class, () -> order.lines().set(0, newOrderLine));
        }
    }
}