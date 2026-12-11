package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoursePurchaseTest {

    private CoursePurchase coursePurchase;

    @BeforeEach
    public void setUp() {
        coursePurchase = new CoursePurchase("ALG_1", 1, "Mathematics");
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
            assertEquals("Mathematics", coursePurchase.subject());
        }
    }

}
