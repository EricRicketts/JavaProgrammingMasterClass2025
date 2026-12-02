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
            assertEquals("IN_QUEUE", Status.IN_QUEUE.name());
        }

        @Test
        public void testStatusInProgressValue() {
            assertEquals("ASSIGNED", Status.ASSIGNED.name());
        }

        @Test
        public void testStatusNotYetAssignedValue() {
            assertEquals("IN_PROGRESS", Status.IN_PROGRESS.name());
        }
    }

    @Nested
    @DisplayName("test toString for status values")
    class TestToStringForStatusValues {

        @Test
        public void testToStringForAssignedStatusValue() {
            assertEquals("in queue", Status.IN_QUEUE.toString());
        }

        @Test
        public void testToStringForInProgressStatusValue() {
            assertEquals("assigned", Status.ASSIGNED.toString());
        }

        @Test
        public void testToStringForNotYetAssignedStatusValue() {
            assertEquals("in progress", Status.IN_PROGRESS.toString());
        }
    }
}
