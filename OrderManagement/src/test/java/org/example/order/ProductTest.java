package org.example.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductTest {

    private Product product;
    private String exceptionMessage;

    @BeforeEach
    public void setUp() {
        product = new Product("Book: The Hobbit", new BigDecimal("21.656"));
    }

    @Nested
    @DisplayName("test data checks for product")
    class TestDataChecksForProduct {

        @Test
        public void testNullCheckForName() {
            exceptionMessage = "name";
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Product(null, new BigDecimal("21.45"))
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }

        @Test
        public void testNullCheckForPrice() {
            exceptionMessage = "price";
            NullPointerException exception = assertThrows(
                NullPointerException.class,
                () -> new Product("Elmer Fudd", null)
            );
            assertEquals(exceptionMessage, exception.getMessage());
        }
    }
}
