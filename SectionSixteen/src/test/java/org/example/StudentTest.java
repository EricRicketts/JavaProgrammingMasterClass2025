package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    private StringBuilder bobsNotes, billsNotes;
    private Student bob, bill;

    @BeforeEach
    public void setUp() {
        bobsNotes = new StringBuilder();
        billsNotes = new StringBuilder("Bill struggles with generics");
        bob = new Student("Bob", bobsNotes);
        bill = new Student("Bill", billsNotes);
    }

    @Nested
    @DisplayName("test student getters")
    class TestStudentGetters {

        @Test
        public void testStudentNameGetterForBob() {
            assertEquals("Bob", bob.getName());
        }

        @Test
        public void testStudentNameGetterForBill() {
            assertEquals("Bill", bill.getName());
        }

        @Test
        public void testStudentNotesGetterForBob() {
            assertEquals("", bob.getStudentNotes().toString());
        }

        @Test
        public void testStudentNotesGetterForBill() {
            assertEquals("Bill struggles with generics", bill.getStudentNotes().toString());
        }
    }
}
