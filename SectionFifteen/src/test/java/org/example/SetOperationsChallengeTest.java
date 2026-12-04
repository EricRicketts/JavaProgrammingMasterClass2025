package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SetOperationsChallengeTest {

    Set<Task> expectedUnionOfAllSets = new HashSet<>(
        List.of(
            new Task(
                null,
                "Infrastructure",
                "Logging",
               Priority.HIGH,
               Status.IN_QUEUE
            ),
            new Task(
                null,
                "Infrastructure",
                "DB Access",
                Priority.MEDIUM,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Infrastructure",
                "Security",
                Priority.HIGH,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Infrastructure",
                "Password Policy",
                Priority.MEDIUM,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Design",
                "Task Table",
                Priority.MEDIUM,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Design",
                "Employee Table",
                Priority.MEDIUM,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Design",
                "Cross Reference Tables",
                Priority.HIGH,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Design",
                "Encryption Policy",
                Priority.HIGH,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Access",
                "Write Views",
                Priority.LOW,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Access",
                "Set Up Users",
                Priority.LOW,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Access",
                "Set Up Access Policy",
                Priority.LOW,
                Status.IN_QUEUE
            ),
            new Task(
                "ann",
                "Research",
                "Cloud solutions",
                Priority.MEDIUM,
                Status.IN_PROGRESS
            ),
            new Task(
                "ann",
                "Data Design",
                "Project Table",
                Priority.MEDIUM,
                Status.IN_QUEUE
            )
        )
    );

    Set<Task> expectedIntersectionBetweenAllTasksAndAnnTasks = new HashSet<>(
        List.of(
            new Task(
                null,
                "Infrastructure",
                "Security",
                Priority.HIGH,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Infrastructure",
                "Password Policy",
                Priority.MEDIUM,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Design",
                "Encryption Policy",
                Priority.HIGH,
                Status.IN_QUEUE
            ),
            new Task(
                null,
                "Data Access",
                "Write Views",
                Priority.LOW,
                Status.IN_QUEUE
            )
        )
    );

    Set<Task> expectedDifferenceBetweenBobAndCarolTasks = new HashSet<>(
        List.of(
            new Task(
                "bob",
                "Infrastructure",
                "Security",
                Priority.HIGH,
                Status.IN_PROGRESS
            ),
            new Task(
                "bob",
                    "Data Design",
                    "Encryption Policy",
                Priority.HIGH,
                Status.IN_QUEUE
            )
        )
    );

    private static Set<Task> getDifference(Set<Task> firstSet, Set<Task> secondSet) {
        firstSet.removeAll(secondSet);

        return firstSet;
    }

    private static Set<Task> getIntersection(Set<Task> firstSet, Set<Task> secondSet) {
        firstSet.retainAll(secondSet);

        return firstSet;
    }

    private static Set<Task> getUnion(List<Set<Task>> setsOfTasks) {
        Set<Task> unionOfSets = new HashSet<>();

        for(Set<Task> set : setsOfTasks) {
            unionOfSets.addAll(set);
        }

        return unionOfSets;
    }

    Set<Task> allTasks, annTasks, bobTasks, carolTasks;
    List<Set<Task>> listOfAllSets;

    @BeforeEach
    public void setUp() {
        allTasks = TaskData.getTasks("all");
        annTasks = TaskData.getTasks("ann");
        bobTasks = TaskData.getTasks("bob");
        carolTasks = TaskData.getTasks("carol");
        listOfAllSets = new ArrayList<>(
            List.of(allTasks, annTasks, bobTasks, carolTasks)
        );
    }

    @Nested
    @DisplayName("test union of all sets")
    class TestUnionOfAllSets {

        @Test
        public void testUnionOfAllSets() {
            Set<Task> actualUnionResult = getUnion(listOfAllSets);
            List<Task> expectedUnionResultList = new ArrayList<>(expectedUnionOfAllSets);
            List<Task> actualUnionResultList = new ArrayList<>(actualUnionResult);

            assertEquals(expectedUnionOfAllSets.size(), actualUnionResult.size());
            expectedUnionResultList.sort(null);
            actualUnionResultList.sort(null);
            assertEquals(expectedUnionResultList, actualUnionResultList);
            assertEquals(expectedUnionOfAllSets, actualUnionResult);
        }
    }

    @Nested
    @DisplayName("test the intersection of two sets")
    class TestTheIntersectionOfTwoSets {

        @Test
        public void testIntersectionBetweenAllTasksAndAnnTasks() {
            Set<Task> intersectionBetweenAllAndAnn = getIntersection(allTasks, annTasks);

            assertEquals(expectedIntersectionBetweenAllTasksAndAnnTasks, intersectionBetweenAllAndAnn);
        }
    }

    @Nested
    @DisplayName("test the difference of two sets")
    class TestTheDifferenceOfTwoSets {

        @Test
        public void testDifferenceBetweenBobTasksAndCarolTasks() {
            Set<Task> differenceBetweenBobAndCarol = getDifference(bobTasks, carolTasks);

            assertEquals(expectedDifferenceBetweenBobAndCarolTasks, differenceBetweenBobAndCarol);
        }
    }
}
