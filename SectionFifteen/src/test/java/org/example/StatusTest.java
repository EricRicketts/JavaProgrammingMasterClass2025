package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatusTest {

    @Nested
    @DisplayName("test status values")
    class TestStatusValues {

        @Test
        public void testStatusAssignedValue() {
            assertEquals("ASSIGNED", Status.ASSIGNED.name());
        }

        @Test
        public void testStatusInProgressValue() {
            assertEquals("IN_PROGRESS", Status.IN_PROGRESS.name());
        }

        @Test
        public void testStatusNotYetAssignedValue() {
            assertEquals("NOT_YET_ASSIGNED", Status.NOT_YET_ASSIGNED.name());
        }
    }
}
