package org.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    private Product product, secondProduct;
    private String exceptionMessage, defaultName;
    private BigDecimal defaultPrice;

    @BeforeEach
    public void setUp() {
        product = new Product("Book: The Hobbit", new BigDecimal("21.655"));
        secondProduct = new Product("Book: The Hobbit", new BigDecimal("21.655"));
        exceptionMessage = "Product needs a name and a non-negative price";
        defaultName = "Elmer Fudd";
        defaultPrice = new BigDecimal("11.55");
    }

    @Nested
    @DisplayName("test data checks for product")
    class TestDataChecksForProduct {

        @Test
        public void testNullCheckForProductName() {
            exceptionMessage = "name";
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Product(null, new BigDecimal("21.45"))
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }

        @Test
        public void testNullCheckForProductPrice() {
            exceptionMessage = "price";
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Product(defaultName, null)
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }

        @Test
        public void testEmptyStringCheckForNameOfProduct() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Product("", defaultPrice)
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }

        @Test
        public void testNegativePriceCheckForPriceOfProduct() {
            IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Product(defaultName, new BigDecimal("-0.01"))
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }

        @Test
        public void testRoundDownPriceCheckForPriceOfProduct() {
            product = new Product(defaultName, new BigDecimal("34.154"));
            assertEquals(new BigDecimal("34.15"), product.price());
        }
    }

    @Nested
    @DisplayName("test product getters")
    class TestProductGetters {

        @Test
        public void testProductNameGetter() {
            assertEquals("Book: The Hobbit", product.name());
        }

        @Test
        public void testProductPriceGetter() {
            // Price should round up, so this test is also a round up check for price.
            assertEquals(new BigDecimal("21.66"), product.price());
        }
    }

    @Nested
    @DisplayName("test product equality")
    class TestProductEquality {

        @Test
        public void testProductEquality() {
            assertEquals(product, secondProduct);
        }

        @Test
        public void testProductNonEqualityDifferentNames() {
            secondProduct = new Product("Book: The Fellowship of the Ring", new BigDecimal("21.655"));
            assertNotEquals(product, secondProduct);
        }

        @Test
        public void testProductNonEqualityDifferentPrices() {
            secondProduct = new Product("Book: The Hobbit", new BigDecimal("21.64"));
            assertNotEquals(product, secondProduct);
        }
    }

    @Nested
    @DisplayName("test product hash codes")
    class TestProductHashCodes {

        @Test
        public void testIdenticalObjectsHaveTheSameHashCodes() {
            assertEquals(product.hashCode(), secondProduct.hashCode());
        }

        @Test
        public void testHashCodeIsInvariantAcrossRepeatedCalls() {
            assertEquals(product.hashCode(), product.hashCode());
        }

        @Test
        public void testProductsWithDifferentNamesHaveDifferentHashCodes() {
            secondProduct = new Product("The Fellowship of the Ring", new BigDecimal("21.655"));
            assertNotEquals(product.hashCode(), secondProduct.hashCode());
        }

        @Test
        public void testProductsWithDifferentPricesHaveDifferentHashCodes() {
            secondProduct = new Product("Book: The Hobbit", new BigDecimal("21.65"));
            assertNotEquals(product.hashCode(), secondProduct.hashCode());
        }
    }

    @Nested
    @DisplayName("test product to string")
    class TestProductToStringMethod {

        @Test
        public void testProductToStringMethod() {
            String expectedOutput = "Product[name=Book: The Hobbit, price=21.66]";
            assertEquals(expectedOutput, product.toString());
        }
    }
}
