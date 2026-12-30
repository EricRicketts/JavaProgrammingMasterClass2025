-- Run in a SQL database such as SQLite; this is separate from the in-memory Java app.
CREATE TABLE order_lines (
    order_id TEXT NOT NULL,
    product TEXT NOT NULL,
    unit_price_cents INTEGER NOT NULL CHECK (unit_price_cents >= 0),
    quantity INTEGER NOT NULL CHECK (quantity > 0)
);

INSERT INTO order_lines VALUES ('1001', 'Book', 1250, 2), ('1001', 'Pen', 125, 3);

SELECT order_id, SUM(unit_price_cents * quantity) AS total_cents
FROM order_lines
GROUP BY order_id;

SELECT product, SUM(quantity) AS units_sold
FROM order_lines
GROUP BY product
ORDER BY units_sold DESC;