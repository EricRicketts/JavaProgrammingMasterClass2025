package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonRecordTest {

    private PersonRecord jane, jim, joe, john, johnCopy;
    private String expected;

    @BeforeEach
    public void setUp() {
        jane = new PersonRecord("Jane", "01/01/1930");
        jim = new PersonRecord("Jim", "02/02/1932");
        joe = new PersonRecord("Joe", "03/03/1934");

        PersonRecord[] johnsKids = new PersonRecord[]{jane, jim, joe};
        john = new PersonRecord("John", "05/05/1900", johnsKids);
    }

    @Nested
    @DisplayName("test john person record for mutability")
    class TestJohnPersonRecordForMutability {

        @Test
        public void testJohnPersonRecordForMutability() {
            expected = "John, Date of Birth = 05/05/1900, kids = Jane, Jim, Joe";
            assertEquals(expected, john.toString());
        }

        @Test
        public void testMakeACopyOfJohnPersonRecord() {
            johnCopy = new PersonRecord("John", "05/05/1900");
            expected = "John, Date of Birth = 05/05/1900, kids = , , , , , , , , , , , , , , , , , , , ";
            assertEquals(expected, johnCopy.toString());
        }

        @Test
        public void testChangeTheJohnPersonRecord() {
            /*
                This test is very important to understand, just because an object is contained in a Record
                does not mean it is wholly immutable.  Below in the declaration and assignment PersonRecord[]
                kids = johnCopy.kids(); kids now becomes a reference to the kids field in the johnCopy record.
                This means any changes to the kids local variable will affect the johnCopy record.  We see this
                below, johnCopy.kids() returns an array of instances of PersonRecord.  From the prior test we
                see that no kids were originally given to the johnCopy array of PersonRecord labeled as the kids
                field.  However, johnCopy.kids() returns an array of 20 elements and now the first two elements in
                the array have been initialized to jim and new PersonRecord("Ann", "04/04/1936").  Since the kids
                array of PersonRecord points to the same location in memory as johnCopy.kids() does, then operations
                on the kids array will change values on the PersonRecord[] kids array inherent in the johnCopy
                record.  So the issue here is not so much the immutability of Java Records but the kids field on
                the PersonRecord IS MUTABLE because it is an array and arrays are mutable.
            */
            expected = "John, Date of Birth = 05/05/1900, kids = Jim, Ann, , , , , , , , , , , , , , , , , , ";
            johnCopy = new PersonRecord("John", "05/05/1900");
            PersonRecord[] kids = johnCopy.kids();
            kids[0] = jim;
            kids[1] = new PersonRecord("Ann", "04/04/1936");
            assertEquals(expected, johnCopy.toString());
        }
    }
}
