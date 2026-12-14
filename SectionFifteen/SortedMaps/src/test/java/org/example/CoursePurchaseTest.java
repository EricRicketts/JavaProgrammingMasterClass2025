package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoursePurchaseTest {

    private CoursePurchase coursePurchase;

    @BeforeEach
    public void setUp() {
        coursePurchase = new CoursePurchase(
            "ALG_1",
            1,
            new BigDecimal("20.995"),
            2027,
            147);
    }

    @Nested
    @DisplayName("test CoursePurchaseGetters")
    class TestCoursePurchaseGetters {

        @Test
        public void testCoursePurchaseIdGetter() {
            assertEquals("ALG_1", coursePurchase.courseId());
        }

        @Test
        public void testCoursePurchaseStudentIdGetter() {
            assertEquals(1, coursePurchase.studentId());
        }

        @Test
        public void testCoursePurchaseSubjectIdGetter() {
            assertEquals(new BigDecimal("21.00"), coursePurchase.price());
        }
    }

    @Nested
    @DisplayName("test CoursePurchase Date")
    class TestCoursePurchaseDate {

        @Test
        public void testCoursePurchasePurchaseDate() {
            assertEquals(LocalDate.parse("2027-05-27"), coursePurchase.purchaseDate());
        }
    }
}
