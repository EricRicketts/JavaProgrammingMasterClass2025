### Order management exercise

This command-line application imports orders into an in-memory order book and prints order totals and revenue by product. See `DESIGN.md` for the object-oriented and generic design.

### Build and run

Install JDK 25 or later and Maven. Run these commands from the `OrderManagement` project directory:

```bash
mvn package
java -cp target/classes org.example.order.OrderApplication examples/orders.tsv
```

The sample has two orders and total revenue of `41.25`. Run `mvn test` to execute the tests. The program returns a nonzero exit code for a missing file, malformed data, or incorrect arguments.

### Input

Use a UTF-8 file without a header, with one line per order item and four tab-separated fields: order ID, product name, unit price, and positive integer quantity. Repeated order IDs add items to the same order. Prices must be non-negative decimal values. An empty file is valid; blank or malformed lines are errors with a line number. Data is held in memory and is not saved by the application.

### Practice

Run the statements in `examples/sql-practice.sql` in SQLite or another compatible database to practice tables, inserts, grouping, and aggregation. SQL is separate from the application; there is no JDBC persistence. Try changing a quantity, adding tests for it, and explaining defensive copies, strategy polymorphism, wildcard bounds, and stream grouping without notes. Use the debugger to follow an imported row and `git diff` to review your changes.