package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskTest {

    private Task task;

    @BeforeEach
    public void setUp() {
        task = new Task(
            "Eric",
            "Infrastructure",
            "Security",
            Priority.MEDIUM,
            Status.IN_PROGRESS);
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
            assertEquals(Status.IN_PROGRESS, task.getStatus());
        }

        @Test
        public void testGetProjectPriority() {
            assertEquals(Priority.MEDIUM, task.getPriority());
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
            assertEquals(Status.IN_PROGRESS, task.getStatus());
            task.setStatus(Status.IN_QUEUE);

            assertEquals(Status.IN_QUEUE, task.getStatus());
        }

        @Test
        public void testSetProjectPriority() {
            assertEquals(Priority.MEDIUM, task.getPriority());
            task.setPriority(Priority.LOW);

            assertEquals(Priority.LOW, task.getPriority());
        }
    }

    @Nested
    @DisplayName("test comparable on Task Class")
    class TestComparableOnTaskClass {

        @Test
        public void testSortByProjectName() {

            Task firstTask = new Task(
                "Eric",
                "Fund",
                "Baker",
                Priority.LOW,
                Status.IN_QUEUE);

            Task secondTask = new Task(
                "Eric",
                "Helo",
                "Tight",
                Priority.LOW,
                Status.IN_QUEUE);

            Task thirdTask = new Task(
                "Eric",
                "Tetris",
                "Loose",
                Priority.LOW,
                Status.IN_QUEUE);

            Set<Task> tasks = new HashSet<>(
                List.of(
                    firstTask,
                    secondTask,
                    thirdTask
                )
            );

            List<Task> listOfTasks = new ArrayList<>(
                List.of(
                    secondTask,
                    thirdTask,
                    firstTask
                )
            );

            List<Task> sortedListOfTasks = new ArrayList<>(
                List.of(
                    firstTask,
                    secondTask,
                    thirdTask
                )
            );

            Collections.sort(listOfTasks);

            assertEquals(sortedListOfTasks, listOfTasks);
        }

        @Test
        public void testSortByProjectDescription() {
            Task firstTask = new Task(
                "Eric",
                "Fund",
                "Loose",
                Priority.LOW,
                Status.IN_QUEUE);

            Task secondTask = new Task(
                "Eric",
                "Fund",
                "Tight",
                Priority.LOW,
                Status.IN_QUEUE);

            Task thirdTask = new Task(
                "Eric",
                "Fund",
                "Bare",
                Priority.LOW,
                Status.IN_QUEUE);

            List<Task> listOfTasks = new ArrayList<>(
                List.of(
                    firstTask,
                    secondTask,
                    thirdTask
                )
            );

            List<Task> sortedListOfTasks = new ArrayList<>(
                List.of(
                    thirdTask,
                    firstTask,
                    secondTask
                )
            );

            Collections.sort(listOfTasks);

            assertEquals(sortedListOfTasks, listOfTasks);
        }
    }
}