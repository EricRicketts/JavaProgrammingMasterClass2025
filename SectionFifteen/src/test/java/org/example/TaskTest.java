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
        task = new Task(
            "Eric",
            "Infrastructure",
            "Security",
            Status.IN_PROGRESS,
            Priority.MEDIUM);
    }

    @Nested
    @DisplayName("test task getters")
    class TestTaskGetters {

        @Test
        public void testAssigneeGetter() {
            assertEquals("Eric", task.getAssignee());
        }

        @Test
        public void testProjectNameGetter() {
            assertEquals("Infrastructure", task.getProjectName());
        }

        @Test
        public void testProjectDescriptionGetter() {
            assertEquals("Security", task.getProjectDescription());
        }

        @Test
        public void testGetProjectStatus() {
            assertEquals("in progress", task.getStatus());
        }

        @Test
        public void testGetProjectPriority() {
            assertEquals("Medium", task.getPriority());
        }
    }

    @Nested
    @DisplayName("test task setters")
    class TestTaskSetters {

        @Test
        public void testAssigneeSetter() {
            assertEquals("Eric", task.getAssignee());
            task.setAssignee("Bruce");

            assertEquals("Bruce", task.getAssignee());
        }

        @Test
        public void testProjectNameSetter() {
            assertEquals("Infrastructure", task.getProjectName());
            task.setProjectName("Data Design");

            assertEquals("Data Design", task.getProjectName());
        }

        @Test
        public void testProjectDescriptionSetter() {
            assertEquals("Security", task.getProjectDescription());
            task.setProjectDescription("Password Policy");

            assertEquals("Password Policy", task.getProjectDescription());
        }

        @Test
        public void testSetProjectStatus() {
            assertEquals("in progress", task.getStatus());
            task.setStatus(Status.NOT_YET_ASSIGNED);

            assertEquals("not yet assigned", task.getStatus());
        }

        @Test
        public void testSetProjectPriority() {
            assertEquals("Medium", task.getPriority());
            task.setPriority(Priority.LOW);

            assertEquals("Low", task.getPriority());
        }
    }
}
