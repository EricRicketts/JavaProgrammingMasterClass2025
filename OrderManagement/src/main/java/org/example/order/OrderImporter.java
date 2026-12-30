package org.example.order;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OrderImporter {
    private OrderImporter() {
    }

    public static List<Order> read(Path path) throws IOException {
        Map<String, List<OrderLine>> orders = new LinkedHashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String row;
            int lineNumber = 0;
            while ((row = reader.readLine()) != null) {
                lineNumber++;
                String[] fields = row.split("\t", -1);
                if (fields.length != 4) {
                    throw new IOException("Line " + lineNumber + ": expected four tab-separated fields");
                }
                try {
                    String id = fields[0].trim();
                    if (id.isBlank()) {
                        throw new IllegalArgumentException("Order ID must not be blank");
                    }
                    Product product = new Product(fields[1].trim(), new BigDecimal(fields[2].trim()));
                    OrderLine line = new OrderLine(product, Integer.parseInt(fields[3].trim()));
                    orders.computeIfAbsent(id, ignored -> new ArrayList<>()).add(line);
                } catch (IllegalArgumentException ex) {
                    throw new IOException("Line " + lineNumber + ": " + ex.getMessage(), ex);
                }
            }
        }
        return orders.entrySet().stream().map(entry -> new Order(entry.getKey(), entry.getValue())).toList();
    }
}