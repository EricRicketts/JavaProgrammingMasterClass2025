package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    private Student student;

    @BeforeEach
    public void setUp() {
        Student.lastId = 1;
        student =  new Student("Fred Smith");
    }

    @Nested
    @DisplayName("test student getters")
    class TestStudentGetters {

        @Test
        public void testStudentNameGetter() {
            assertEquals("Fred Smith", student.getName());
        }

        @Test
        public void testStudentIdGetter() {
            assertEquals(1, student.getId());
        }
    }
}
