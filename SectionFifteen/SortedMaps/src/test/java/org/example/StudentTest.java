package org.example;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {

    private Student student, secondStudent;
    private Course firstCourse, secondCourse, thirdCourse, fourthCourse;

    @BeforeEach
    public void setUp() {
        firstCourse = new Course("ENG_1", "Early British Literature", "English");
        secondCourse = new Course("ALG_2", "Algebra Two", "Mathematics");
        thirdCourse = new Course("CHEM_2", "Chemistry Two", "Chemistry");
        fourthCourse = new Course("HIST_2", "American History Two", "History");

        Student.lastId = 1;
        student =  new Student("Fred Smith", new ArrayList<>(List.of(firstCourse, secondCourse)));
        secondStudent = new Student("Patty Smith", firstCourse);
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

        @Test
        public void testSecondStudentNameGetter() {
            assertEquals("Patty Smith", secondStudent.getName());
        }

        @Test
        public void testSecondStudentIdGetter() {
            assertEquals(2, secondStudent.getId());
        }
    }

    @Nested
    @DisplayName("test student toString")
    class TestStudentToString {

        @Test
        public void testStudentToString() {
            String expected = "[1] : Early British Literature, Algebra Two";
            assertEquals(expected, student.toString());

            thirdCourse = new Course("CHEM_1", "Chemistry One", "Science");
            student.addCourse(thirdCourse);

            expected = "[1] : Early British Literature, Algebra Two, Chemistry One";
            assertEquals(expected, student.toString());
        }

        @Test
        public void testSecondStudentToString() {
            String expected = "[2] : Early British Literature";
            assertEquals(expected, secondStudent.toString());
        }
    }

    @Nested
    @DisplayName("test add and remove course")
    class TestAddAndRemoveCourse {

        @Test
        public void testAddingOneCourse() {
            assertEquals(2, student.getCourses().size());
            student.addCourse(thirdCourse);

            assertEquals(3, student.getCourses().size());
        }

        @Test
        public void testAddingTwoCourses() {
            assertEquals(2, student.getCourses().size());
            student.addCourse(thirdCourse);
            student.addCourse(fourthCourse);

            assertEquals(4, student.getCourses().size());
        }

        @Test
        public void testRemoveACourse() {
            assertEquals(2, student.getCourses().size());
            student.addCourse(thirdCourse);
            student.addCourse(fourthCourse);

            assertEquals(4, student.getCourses().size());
            Course course = new Course("ALG_2", "Algebra Two", "Mathematics");

            student.removeCourse(course);
            assertEquals(3, student.getCourses().size());
        }
    }
}
