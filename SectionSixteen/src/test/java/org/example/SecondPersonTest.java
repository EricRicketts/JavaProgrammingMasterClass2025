package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class SecondPersonTest {

    private SecondPerson joe, jim, jack, jane, jill;
    private SecondPerson[] persons, personsCopy;

    @BeforeEach
    public void setUp() {
        joe = new SecondPerson("Joe", "01/01/1961", null);
        jim = new SecondPerson("Jim", "02/02/1962", null);
        jack = new SecondPerson("Jack", "03/03/1963", new SecondPerson[]{joe, jim});
        jane = new SecondPerson("Jane", "04/04/1964", null);
        jill = new SecondPerson("Jill", "05/05/1965", new SecondPerson[]{joe, jim});

        persons = new SecondPerson[]{joe, jim, jack, jane, jill};
        personsCopy = Arrays.copyOf(persons, persons.length);
    }

    @Nested
    @DisplayName("test shallow copy")
    class TestShallowCopy {

        @Test
        public void testEachInstanceOfPersonsAndPersonsCopyReferToTheSameObject() {
            for (int index = 0; index < persons.length; index+=1) {
                assertTrue(Objects.equals(persons[index], personsCopy[index]));
            }
        }

        @Test
        public void testJackAndJillKids() {
            assertArrayEquals(new SecondPerson[]{joe, jim}, jack.kids());
            assertArrayEquals(new SecondPerson[]{joe, jim}, jill.kids());
        }

        @Test
        public void testChangingJillKids() {
            var jillKids = personsCopy[4].kids();
            assertArrayEquals(new SecondPerson[]{joe, jim}, jillKids);

            jillKids[1] = jane;
            assertArrayEquals(new SecondPerson[]{joe, jane}, jillKids);
        }

        @Test
        public void testNewSecondPersonArray() {
            SecondPerson[] personsCopy = new SecondPerson[5];
            for (int index = 0; index < personsCopy.length; index+=1) {
                SecondPerson current = persons[index];
                var kids = current.kids() == null ? null :
                    Arrays.copyOf(current.kids(), current.kids().length);
                personsCopy[index] = new SecondPerson(current.name(), current.dateOfBirth(), kids);
            }
            assertEquals(persons[4], personsCopy[4]);
            var jillKids = personsCopy[4].kids();
            jillKids[1] = jane;
            assertArrayEquals(new SecondPerson[]{joe, jane}, jillKids);
            assertArrayEquals(new SecondPerson[]{joe, jim}, persons[4].kids());
        }
    }
}