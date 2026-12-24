package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonTest {

    private Person jane, jim, joe, john;

    @BeforeEach
    public void setUp() {
        jane = new Person();
        jane.setName("Jane");
        jim = new Person();
        jim.setName("Jim");
        joe = new Person();
        joe.setName("Joe");

        john = new Person();
        john.setName("John");
        john.setDateOfBirth("05/05/1900");
        john.setKids(new Person[]{jane, jim, joe});
    }

    @Nested
    @DisplayName("test john data")
    class TestJohnData {

        @Test
        public void testJohnData() {
            String expected = "John, Date of Birth = 05/05/1900, kids = Jane, Jim, Joe";
            assertEquals(expected, john.toString());
        }
    }

}
