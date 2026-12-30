package org.example.order;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

class OrderBookTest {
    @Test
    void indexesOrdersAndDeduplicatesProductNames() {
        OrderBook book = new OrderBook();
        Order order = new Order("1", List.of(new OrderLine(new Product("Book", BigDecimal.ONE), 1),
                new OrderLine(new Product("Book", BigDecimal.TEN), 2)));
        book.add(order);
        assertEquals(order, book.get("1"));
        assertEquals(Set.of("Book"), book.productNames());
        assertThrows(UnsupportedOperationException.class, () -> book.orders().clear());
        assertThrows(UnsupportedOperationException.class, () -> book.productNames().clear());
        assertThrows(IllegalArgumentException.class, () -> book.add(order));
        assertThrows(IllegalArgumentException.class, () -> book.get("missing"));
    }

    @Test
    void genericMappingAcceptsSupertypesAndEmptyCollections() {
        Function<Object, String> stringify = Object::toString;
        assertEquals(List.of("1", "2"), OrderBook.mapValues(List.of(1, 2), stringify));
        assertEquals(List.of(), OrderBook.mapValues(List.<Integer>of(), stringify));
        assertThrows(NullPointerException.class, () -> OrderBook.mapValues(null, stringify));
    }
}