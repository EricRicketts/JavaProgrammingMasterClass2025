package org.example.order;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;

public final class OrderBook {
    private final Map<String, Order> orders = new LinkedHashMap<>();

    public void add(Order order) {
        Objects.requireNonNull(order, "order");
        if (orders.putIfAbsent(order.id(), order) != null) {
            throw new IllegalArgumentException("Duplicate order ID: " + order.id());
        }
    }

    public Order get(String id) {
        Order order = orders.get(Objects.requireNonNull(id, "id"));
        if (order == null) {
            throw new IllegalArgumentException("Unknown order ID: " + id);
        }
        return order;
    }

    public List<Order> orders() {
        return List.copyOf(orders.values());
    }

    public Set<String> productNames() {
        Set<String> names = new LinkedHashSet<>();
        for (Order order : orders.values()) {
            for (OrderLine line : order.lines()) {
                names.add(line.product().name());
            }
        }
        return java.util.Collections.unmodifiableSet(names);
    }

    public static <T, R> List<R> mapValues(Collection<? extends T> values,
                                           Function<? super T, ? extends R> mapper) {
        Objects.requireNonNull(values, "values");
        Objects.requireNonNull(mapper, "mapper");
        List<R> result = new ArrayList<>();
        for (T value : values) {
            result.add(mapper.apply(value));
        }
        return List.copyOf(result);
    }
}