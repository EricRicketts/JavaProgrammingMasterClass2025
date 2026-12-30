package org.example.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class OrderApplicationTest {
    @TempDir
    Path directory;

    @Test
    void reportsResultsAndErrors() throws Exception {
        Path input = directory.resolve("orders.tsv");
        Files.writeString(input, "1\tBook\t4.50\t2\n");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        ByteArrayOutputStream errors = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(output, true, StandardCharsets.UTF_8);
             PrintStream err = new PrintStream(errors, true, StandardCharsets.UTF_8)) {
            assertEquals(0, OrderApplication.run(new String[]{input.toString()}, out, err));
            assertTrue(output.toString(StandardCharsets.UTF_8).contains("Total revenue: 9.00"));
            assertEquals(2, OrderApplication.run(new String[]{}, out, err));
            assertEquals(1, OrderApplication.run(new String[]{directory.resolve("missing").toString()}, out, err));
            assertTrue(errors.toString(StandardCharsets.UTF_8).contains("Could not import orders"));
        }
    }
}