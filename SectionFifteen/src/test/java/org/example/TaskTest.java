package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskTest {

    private Task task;

    @BeforeEach
    public void setUp() {
//        task = new Task("Eric", "Infrastructure", "Security", IN_PROGRESS, MEDIUM);
    }

    @Nested
    @DisplayName("test task getters")
    class TestTaskGetters {

        @Test
        public void testAssigneeGetter() {
//            assertEquals("Eric", task.getAssignee());
        }
    }
}
