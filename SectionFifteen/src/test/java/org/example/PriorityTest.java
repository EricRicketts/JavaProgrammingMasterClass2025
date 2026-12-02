package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PriorityTest {

    @Nested
    @DisplayName("test priority values")
    class TestPriorityValues {

        @Test
        public void testPriorityLowValue() {
            assertEquals("LOW", Priority.LOW.name());
        }

        @Test
        public void testPriorityMediumValue() {
            assertEquals("MEDIUM", Priority.MEDIUM.name());
        }

        @Test
        public void testPriorityHighValue() {
            assertEquals("HIGH", Priority.HIGH.name());
        }
    }

    @Nested
    @DisplayName("test each toString for priority value")
    class TestToStringForEachPriorityValue {

        @Test
        public void testToStringForLowPriorityValue() {
            assertEquals("Low", Priority.LOW.toString());
        }

        @Test
        public void testToStringForMediumPriorityValue() {
            assertEquals("Medium", Priority.MEDIUM.toString());
        }

        @Test
        public void testToStringForHighPriorityValue() {
            assertEquals("High", Priority.HIGH.toString());
        }
    }
}
