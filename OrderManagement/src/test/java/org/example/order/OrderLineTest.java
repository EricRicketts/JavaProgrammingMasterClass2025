package org.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class OrderLineTest {

    private OrderLine orderLine, secondOrderLine;
    private String errorMessage;

    @BeforeEach
    public void setUp() {
        orderLine = new OrderLine(
            new Product("Book", new BigDecimal("23.55")),
            2);
        secondOrderLine = new OrderLine(
            new Product("Book", new BigDecimal("23.55")),
            2);
        errorMessage = "Quantity must be positive";
    }

    @Nested
    @DisplayName("test constructor checks")
    class TestOrderLineConstructorChecks {

        @Test
        public void testNonNullProductArgumentCheck() {
            errorMessage = "product";
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new OrderLine(null, 2)
            );
            assertEquals(errorMessage, exception.getMessage());
        }

        @Test
        public void testQuantityZeroArgumentCheck() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new OrderLine(
                    new Product("FooBar", new BigDecimal("3.45")), 0)
            );
            assertEquals(errorMessage, exception.getMessage());
        }

        @Test
        public void testQuantityLessThanZeroArgumentCheck() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new OrderLine(
                    new Product("FooBar", new BigDecimal("3.45")), -1)
            );
            assertEquals(errorMessage, exception.getMessage());
        }
    }

    @Nested
    @DisplayName("test OrderLine equality")
    class TestOrderLineEquality {

        @Test
        public void testOrderLineEquality() {
            assertEquals(orderLine, secondOrderLine);
        }

        @Test
        public void testOrderLineNonEqualityDifferentProductNames() {
            secondOrderLine = new OrderLine(
                new Product("Star Wars Lego Set", new BigDecimal("23.55")),
                2);
            assertNotEquals(orderLine, secondOrderLine);
        }

        @Test
        public void testOrderLineNonEqualityDifferentProductPrices() {
            secondOrderLine = new OrderLine(
                new Product("Book", new BigDecimal("23.54")),
                2);
            assertNotEquals(orderLine, secondOrderLine);
        }

        @Test
        public void testOrderLineNonEqualityDifferentProductQuantity() {
            secondOrderLine = new OrderLine(
                new Product("Book", new BigDecimal("23.55")),
                1);
            assertNotEquals(orderLine, secondOrderLine);
        }
    }

    @Nested
    @DisplayName("test OrderLine hash codes")
    class TestOrderLineHashCodes {

        @Test
        public void testIdenticalOrderLineObjectsHaveTheSameHashCodes() {
            assertEquals(orderLine.hashCode(), secondOrderLine.hashCode());
        }

        @Test
        public void testRepeatedCallsDoesNotChangeTheOrderLineHashCode() {
            assertEquals(orderLine.hashCode(), orderLine.hashCode());
        }

        @Test
        public void testOrderLinesWithDifferentProductNamesHaveDifferentHashCodes() {
            secondOrderLine = new OrderLine(
                new Product("Lego Set", new BigDecimal("23.55")),
                2);

            assertNotEquals(orderLine.hashCode(), secondOrderLine.hashCode());
        }

        @Test
        public void testOrderLinesWithDifferentProductPricesHaveDifferentHashCodes() {
            secondOrderLine = new OrderLine(
                new Product("Book", new BigDecimal("23.54")),
                2);

            assertNotEquals(orderLine.hashCode(), secondOrderLine.hashCode());
        }

        @Test
        public void testOrderLinesWithDifferentProductQuantitiesHaveDifferentHashCodes() {
            secondOrderLine = new OrderLine(
                new Product("Book", new BigDecimal("23.55")),
                1);

            assertNotEquals(orderLine.hashCode(), secondOrderLine.hashCode());
        }
    }

    @Nested
    @DisplayName("test subtotal calculation")
    class TestSubTotalCalculation {

        @Test
        public void testSubTotalCalculation() {
            BigDecimal expectedSubTotal = new BigDecimal("47.10");

            assertEquals(expectedSubTotal, orderLine.subtotal());
        }
    }

    @Nested
    @DisplayName("test order line to string")
    class TestOrderLineToString {

        @Test
        public void testOrderLineToString() {
            String expected = "OrderLine[product=Product[name=Book, price=23.55], quantity=2]";
            assertEquals(expected, orderLine.toString());
        }
    }
}
