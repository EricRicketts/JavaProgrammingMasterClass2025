package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    private Course course;

    @BeforeEach
    public void setUp() {
        course = new Course("ALG_1", "Algebra One", "Mathematics");
    }

    @Nested
    @DisplayName("test course getters")
    class TestCourseGetters {

        @Test
        public void testCourseIdGetter() {
            assertEquals("ALG_1", course.courseId());
        }

        @Test
        public void testCourseNameGetter() {
            assertEquals("Algebra One", course.name());
        }

        @Test
        public void testCourseSubjectGetter() {
            assertEquals("Mathematics", course.subject());
        }
    }
}
