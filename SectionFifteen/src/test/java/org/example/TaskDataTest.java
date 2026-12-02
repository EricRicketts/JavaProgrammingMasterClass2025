package org.example;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TaskDataTest {

    private String expectedAllData = """
     __________________________________________________________________________________________
     All Tasks
     __________________________________________________________________________________________
     Data Access          Set Up Access Policy      Low        null       in queue
     Data Access          Set Up Users              Low        null       in queue
     Data Access          Write Views               Low        null       in queue
     Data Design          Cross Reference Tables    High       null       in queue
     Data Design          Employee Table            Medium     null       in queue
     Data Design          Encryption Policy         High       null       in queue
     Data Design          Task Table                Medium     null       in queue
     Infrastructure       DB Access                 Medium     null       in queue
     Infrastructure       Logging                   High       null       in queue
     Infrastructure       Password Policy           Medium     null       in queue
     Infrastructure       Security                  High       null       in queue
     """;

    private String expectedAnnData = """
    __________________________________________________________________________________________
    Ann's Tasks
    __________________________________________________________________________________________
    Data Access          Write Views               Low        ann        in progress
    Data Design          Encryption Policy         High       ann        in queue
    Data Design          Project Table             Medium     ann        in queue
    Infrastructure       Password Policy           Medium     ann        in progress
    Infrastructure       Security                  High       ann        in progress
    Research             Cloud solutions           Medium     ann        in progress
    """;

    private String expectedBobData = """
    __________________________________________________________________________________________
    Bob's Tasks
    __________________________________________________________________________________________
    Data Access          Write Views               Low        bob        in progress
    Data Design          Encryption Policy         High       bob        in queue
    Infrastructure       Password Policy           Medium     bob        in queue
    Infrastructure       Security                  High       bob        in progress
    """;

    private String expectedCarolData = """
    __________________________________________________________________________________________
    Carol's Tasks
    __________________________________________________________________________________________
    Data Access          Write Views               Low        carol      in queue
    Data Design          Task Table                High       carol      in queue
    Infrastructure       DB Access                 Medium     carol      in queue
    Infrastructure       Logging                   High       carol      in progress
    Infrastructure       Password Policy           Medium     carol      in queue
    """;

    private String expectedAnnDataSorted = """
    __________________________________________________________________________________________
    Ann's Tasks
    __________________________________________________________________________________________
    Infrastructure       Security                  High       ann        in progress
    Data Design          Encryption Policy         High       ann        in queue
    Research             Cloud solutions           Medium     ann        in progress
    Infrastructure       Password Policy           Medium     ann        in progress
    Data Design          Project Table             Medium     ann        in queue
    Data Access          Write Views               Low        ann        in progress
    """;

    public static String sortAndPrint(
        String header,
        Collection<Task> collection
    ) {
        return sortAndPrint(header, collection, null);
    }
    private static String sortAndPrint(
        String header,
        Collection<Task> collection,
        Comparator<Task> sorter
    ) {

        StringBuilder output = new StringBuilder();
        String lineSeparator = "_".repeat(90);

        output.append(lineSeparator).append("\n");
        output.append(header).append("\n");
        output.append(lineSeparator).append("\n");

        List<Task> list = new ArrayList<>(collection);
        list.sort(sorter);
        list.forEach(task -> output.append(task).append("\n"));

        return output.toString();
    }

    @Test
    public void testAllDataOutput() {
        Set<Task> allTasks = TaskData.getTasks("all");
        String allTasksResult = sortAndPrint("All Tasks", allTasks);

        assertEquals(expectedAllData, allTasksResult);
    }

    @Test
    public void testAnnDataOutput() {
        Set<Task> annTasks = TaskData.getTasks("ann");
        String annTasksResult = sortAndPrint("Ann's Tasks", annTasks);

        assertEquals(expectedAnnData, annTasksResult);
    }

    @Test
    public void testBobDataOutput() {
        Set<Task> bobTasks = TaskData.getTasks("bob");
        String bobTasksResult = sortAndPrint("Bob's Tasks", bobTasks);

        assertEquals(expectedBobData, bobTasksResult);
    }

    @Test
    public void testCarolDataOutput() {
        Set<Task> carolTasks = TaskData.getTasks("carol");
        String carolTasksResult = sortAndPrint("Carol's Tasks", carolTasks);

        assertEquals(expectedCarolData, carolTasksResult);
    }

    @Test
    public void testSortByPriority() {
        Comparator<Task> sortByPriority = Comparator.comparing(Task::getPriority);
        Set<Task> annTasks = TaskData.getTasks("ann");
        String annTasksResult = sortAndPrint("Ann's Tasks", annTasks, sortByPriority);

        assertEquals(expectedAnnDataSorted, annTasksResult);
    }
}
