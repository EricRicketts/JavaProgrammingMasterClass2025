package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourseAndStudentTest {

    private static SequencedMap<String, CoursePurchase> purchases = new LinkedHashMap<>();
    private static Map<String, CoursePurchase> expectedPurchaes = new LinkedHashMap<>();
    private static NavigableMap<String, Student> students = new TreeMap<>();

    private static void addPurchase(String name, Course course, BigDecimal price) {
        Student existingStudent = students.get(name);
        if (existingStudent == null) {
            existingStudent = new Student(name, course);
            students.put(name, existingStudent);
        } else {
            existingStudent.addCourse(course);
        }

        int day = purchases.size() + 1;
        String key = course.courseId() + "_" + existingStudent.getId();
        int year = LocalDate.now().getYear();

        CoursePurchase purchase = new CoursePurchase(
            course.courseId(), existingStudent.getId(), price, year, day
        );

        purchases.put(key, purchase);
    }

    Course java, python, javascript;

    @BeforeEach
    public void setUp() {
        students.clear();
        purchases.clear();
        Student.lastId = 1;
        java = new Course("jmc101", "Java Master Class", "Java");
        python = new Course("pyt101", "Python Master Class", "Python");
        javascript = new Course("js101", "Javascript Master Class", "Javascript");

        addPurchase("Mary Martin", java, new BigDecimal("129.99"));
        addPurchase("Andy Martin", python, new BigDecimal("139.99"));
        addPurchase("Mary Martin", javascript, new BigDecimal("119.99"));
        addPurchase("Joe Jones", java, new BigDecimal("129.99"));
        addPurchase("Bill Brown", python, new BigDecimal("139.99"));
        addPurchase("Jill Brown", javascript, new BigDecimal("119.99"));
    }

    @Nested
    @DisplayName("test stored purchases")
    class TestStoredPurchases {

        @Test
        public void testStoredPurchases() {
            String expected = """
                jmc101_1=CoursePurchase[courseId=jmc101, studentId=1, price=129.99, year=2026, dayOfYear=1]
                pyt101_2=CoursePurchase[courseId=pyt101, studentId=2, price=139.99, year=2026, dayOfYear=2]
                js101_1=CoursePurchase[courseId=js101, studentId=1, price=119.99, year=2026, dayOfYear=3]
                jmc101_3=CoursePurchase[courseId=jmc101, studentId=3, price=129.99, year=2026, dayOfYear=4]
                pyt101_4=CoursePurchase[courseId=pyt101, studentId=4, price=139.99, year=2026, dayOfYear=5]
                js101_5=CoursePurchase[courseId=js101, studentId=5, price=119.99, year=2026, dayOfYear=6]
                """;
            StringBuilder sb = new StringBuilder();
            assertEquals(6, purchases.size());

            for(Map.Entry<String, CoursePurchase> purchase : purchases.entrySet()) {
                sb.append(purchase.toString()).append("\n");
            }

            assertEquals(expected, sb.toString());
        }

        @Test
        public void testStudentPurchases() {
            for (Map.Entry<String, Student> student : students.entrySet()) {
                String key = student.getKey();
                Student value = student.getValue();

                switch (key) {
                    case "Mary Martin" ->
                        assertEquals(2, value.getCourses().size());
                    case "Andy Martin", "Joe Jones", "Bill Brown", "Jill Brown" ->
                        assertEquals(1, value.getCourses().size());
                }
            }
        }
    }

    @Nested
    @DisplayName("test get first and last entries")
    class TestGetFirstAndLastEntries {

        @Test
        public void testFirstEntryInPurchases() {
            CoursePurchase expectedPurchase = new CoursePurchase(
                "jmc101",
                1,
                new BigDecimal("129.99"),
                2026,
                1);
            Map.Entry<String, CoursePurchase> firstPurchase = purchases.firstEntry();

            assertEquals("jmc101_1", firstPurchase.getKey());
            assertEquals(expectedPurchase, firstPurchase.getValue());
        }

        @Test
        public void testLastEntryInPurchases() {
            CoursePurchase expectedPurchase = new CoursePurchase(
                "js101",
                5,
                new BigDecimal("119.99"),
                2026,
                6);
            Map.Entry<String, CoursePurchase> lastPurchase = purchases.lastEntry();

            assertEquals("js101_5", lastPurchase.getKey());
            assertEquals(expectedPurchase, lastPurchase.getValue());
        }
    }

    @Test
    public void testFirstEntryAfterDescendingOrder() {
        CoursePurchase expectedPurchase = new CoursePurchase(
            "js101",
            5,
            new BigDecimal("119.99"),
            2026,
            6);
        Map.Entry<String, CoursePurchase> firstEntryReversedPurchases = purchases.reversed().firstEntry();

        assertEquals("js101_5", firstEntryReversedPurchases.getKey());
        assertEquals(expectedPurchase, firstEntryReversedPurchases.getValue());
    }

    @Test
    public void testLastEntryAfterDescendingOrder() {
        CoursePurchase expectedPurchase = new CoursePurchase(
            "jmc101",
            1,
            new BigDecimal("129.99"),
            2026,
            1);
        Map.Entry<String, CoursePurchase> lastEntryReversedPurchases = purchases.reversed().lastEntry();

        assertEquals("jmc101_1", lastEntryReversedPurchases.getKey());
        assertEquals(expectedPurchase, lastEntryReversedPurchases.getValue());
    }
}
