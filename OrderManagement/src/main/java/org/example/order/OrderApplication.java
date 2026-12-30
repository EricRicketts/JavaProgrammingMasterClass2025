package org.example.order;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public final class OrderApplication {
    private OrderApplication() {
    }

    public static void main(String[] args) {
        int status = run(args, System.out, System.err);
        if (status != 0) {
            System.exit(status);
        }
    }

    public static int run(String[] args, PrintStream out, PrintStream err) {
        if (args.length != 1) {
            err.println("Usage: OrderApplication <orders.tsv>");
            return 2;
        }
        try {
            OrderBook book = new OrderBook();
            for (Order order : OrderImporter.read(Path.of(args[0]))) {
                book.add(order);
            }
            out.println("Orders: " + book.orders().size());
            for (Order order : book.orders()) {
                out.println(order.id() + ": " + order.total(new StandardPricing()).toPlainString());
            }
            out.println("Total revenue: " + OrderSummary.totalRevenue(book.orders()).toPlainString());
            OrderSummary.revenueByProduct(book.orders()).entrySet().stream()
                    .sorted(java.util.Map.Entry.comparingByKey())
                    .forEach(entry -> out.println(entry.getKey() + ": " + entry.getValue().toPlainString()));
            return 0;
        } catch (IOException | InvalidPathException ex) {
            err.println("Could not import orders: " + ex.getMessage());
            return 1;
        }
    }
}