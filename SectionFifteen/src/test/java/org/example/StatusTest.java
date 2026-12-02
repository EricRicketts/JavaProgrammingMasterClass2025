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

    @Nested
    @DisplayName("test toString for status values")
    class TestToStringForStatusValues {

        @Test
        public void testToStringForAssignedStatusValue() {
            assertEquals("assigned", Status.ASSIGNED.toString());
        }

        @Test
        public void testToStringForInProgressStatusValue() {
            assertEquals("in progress", Status.IN_PROGRESS.toString());
        }

        @Test
        public void testToStringForNotYetAssignedStatusValue() {
            assertEquals("not yet assigned", Status.NOT_YET_ASSIGNED.toString());
        }
    }
}
