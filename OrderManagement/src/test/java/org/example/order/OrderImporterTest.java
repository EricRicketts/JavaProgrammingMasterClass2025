package org.example.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrderImporterTest {
    @TempDir
    Path directory;

    @Test
    void importsAndSummarizesOrders() throws IOException {
        Path file = directory.resolve("orders.tsv");
        Files.writeString(file, "1\tBook\t10.00\t2\n1\tPen\t2.00\t1\n2\tBook\t10.00\t1\n");
        List<Order> orders = OrderImporter.read(file);
        assertEquals(2, orders.size());
        assertEquals(2, orders.getFirst().lines().size());
        assertEquals(new BigDecimal("32.00"), OrderSummary.totalRevenue(orders));
        assertEquals(Map.of("Book", new BigDecimal("30.00"), "Pen", new BigDecimal("2.00")),
                OrderSummary.revenueByProduct(orders));
    }

    @Test
    void acceptsEmptyFileAndRejectsBadRowsWithLineNumber() throws IOException {
        Path file = directory.resolve("orders.tsv");
        Files.writeString(file, "");
        assertEquals(List.of(), OrderImporter.read(file));
        assertEquals(BigDecimal.ZERO, OrderSummary.totalRevenue(List.of()));
        assertEquals(Map.of(), OrderSummary.revenueByProduct(List.of()));
        Files.writeString(file, "1\tBook\t10\t1\n2\tPen\tbad\t1\n");
        IOException error = assertThrows(IOException.class, () -> OrderImporter.read(file));
        assertTrue(error.getMessage().contains("Line 2"));
        Files.writeString(file, "invalid\n");
        assertThrows(IOException.class, () -> OrderImporter.read(file));
        assertThrows(IOException.class, () -> OrderImporter.read(directory.resolve("missing")));
    }
}