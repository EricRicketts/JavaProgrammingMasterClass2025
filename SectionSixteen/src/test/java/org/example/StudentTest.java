package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StudentTest {

    private StringBuilder bobsNotes, billsNotes;
    private Student bob, bill;
    private List<Student> students, studentsFirstCopy, studentsSecondCopy;

    @BeforeEach
    public void setUp() {
        bobsNotes = new StringBuilder();
        billsNotes = new StringBuilder("Bill struggles with generics");
        bob = new Student("Bob", bobsNotes);
        bill = new Student("Bill", billsNotes);
        students = new ArrayList<>(List.of(bob, bill));
        studentsFirstCopy = new ArrayList<>(students);
        studentsSecondCopy = List.copyOf(students);
    }

    @Nested
    @DisplayName("test student getters")
    class TestStudentGetters {

        @Test
        public void testStudentNameGetterForBob() {
            assertEquals("Bob", bob.getName());
        }

        @Test
        public void testStudentNameGetterForBill() {
            assertEquals("Bill", bill.getName());
        }

        @Test
        public void testStudentNotesGetterForBob() {
            assertEquals("", bob.getStudentNotes().toString());
        }

        @Test
        public void testStudentNotesGetterForBill() {
            assertEquals("Bill struggles with generics", bill.getStudentNotes().toString());
        }
    }

    @Nested
    @DisplayName("test a change to bobs notes changes bob")
    class TestChangesToBobsNotesChangesBob {

        @Test
        public void testAppendANoteToBobsNotes() {
            /*
                In this test Bob's notes, the StringBuilder object itself, has been changed after
                the student Bob was instantiated and had an empty String for his notes upon calling
                the Student constructor for Bob.  However, upon changing the StringBuilder object for
                Bob's notes, this change is picked up by the Student object Bob.  More than likely this
                is an unwanted side effect.
            */
            assertEquals("", bob.getStudentNotes().toString());
            bobsNotes.append("Bob was one of my first students");
            assertEquals("Bob was one of my first students", bob.getStudentNotes().toString());
        }

        @Test
        public void testAddStudentToCopyOfStudentsList() {
            assertEquals(2, students.size());
            assertEquals(2, studentsFirstCopy.size());
            studentsFirstCopy.add(new Student("Bonnie", new StringBuilder()));

            assertEquals(2, students.size());
            assertEquals(3, studentsFirstCopy.size());
        }

        @Test
        public void testUpdateStudentAddedToCopiedCollection() {
            // studentsFirstCopy was instantiated as a new Arraylist so it is modifiable.
            studentsFirstCopy.add(new Student("Bonnie", new StringBuilder()));
            StringBuilder bonniesNotes = studentsFirstCopy.get(2).getStudentNotes();
            bonniesNotes.append("Bonnie is taking three of my courses");

            assertEquals(
                "Bonnie is taking three of my courses",
                studentsFirstCopy.get(2).getStudentNotes().toString()
            );
        }

        @Test
        public void testCannotAddToAnImmutableCollection() {
            // studentsSecondCopy was instantiated using List.copyOf() which returns an
            // immutable list.
            UnsupportedOperationException exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsSecondCopy.add(new Student("Bonnie", new StringBuilder()))
            );
        }

        @Test
        public void testCannotUpdateAnImmutableCollection() {
            UnsupportedOperationException exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsSecondCopy.set(0, new Student("Bonnie", new StringBuilder()))
            );
        }

        @Test
        public void testCannotSortAnImmutableCollection() {
            UnsupportedOperationException exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsSecondCopy.sort(Comparator.comparing(Student::getName))
            );
        }

        @Test
        public void testImmutableCollectionCanHaveChangesIfUnderlyingDataIsMutable() {
            /*
                Though studentsSecondCopy is immutable, the individual elements, namely, the
                StringBuilder for the notes field can be changed.  Really this is properly
                described as an unmodifiable collection, it is an immutable collection only if
                the elements within the collection are fully immutable.
            */
            String newNote = "Bob likes advanced mathematics";
            assertEquals("", studentsSecondCopy.getFirst().getStudentNotes().toString());
            bobsNotes.append(newNote);

            assertEquals(newNote, studentsSecondCopy.getFirst().getStudentNotes().toString());
        }

        @Test
        public void testUnModifiableListUsingCollectionsMethod() {
            // As with the previous tests, I can change the original list and as a side effect
            // the change will be reflected in studentsThirdCopy, I cannot update studentsThirdCopy
            // by adding or removing from the list.
            List<Student> studentsThirdCopy = Collections.unmodifiableList(students);
            String expected = "Bill struggles with generics";
            assertEquals(expected, studentsThirdCopy.get(1).getStudentNotes().toString());

            billsNotes.append(".  Bill now grasps generics.");
            expected = "Bill struggles with generics.  Bill now grasps generics.";
            assertEquals(expected, studentsThirdCopy.get(1).getStudentNotes().toString());

            UnsupportedOperationException exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsThirdCopy.add(new Student("Bonnie", new StringBuilder()))
            );

            exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsThirdCopy.remove(1)
            );

            exception = assertThrows(
                UnsupportedOperationException.class,
                () -> studentsThirdCopy.set(1, new Student("Bonnie", new StringBuilder()))
            );
        }
    }
}
