package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class CourseAndStudentTest {

    private static Map<String, CoursePurchase> purchases = new LinkedHashMap<>();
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

    }
}
