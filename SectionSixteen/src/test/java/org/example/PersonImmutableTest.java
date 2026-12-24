package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonImmutableTest {

    private PersonImmutable jane, jim, joe, john;
    private String expected;

    @BeforeEach
    public void setUp() {
        jane = new PersonImmutable("Jane", "01/01/1930");
        jim = new PersonImmutable("Jim", "02/02/1932");
        joe = new PersonImmutable("Joe", "03/03/1934");

        PersonImmutable[] johnsKids = new PersonImmutable[]{jane, jim, joe};
        john = new PersonImmutable("John", "05/05/1900", johnsKids);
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
        public void testChangeTheJohnPersonRecord() {
            /*
                Note john.getKids() returns a copy of the kids array, not the actual
                kids array internal to the PersonImmutable class.  Thus, changes to the
                kids local variable does not change the internal state of the
                PersonImmutable object -> john.
            */
            PersonImmutable ann = new PersonImmutable("Ann", "04/04/1936");
            expected = "John, Date of Birth = 05/05/1900, kids = Jane, Jim, Joe";
            PersonImmutable[] kids = john.getKids();
            // Verify the contents of the local variable kids before modifying it.  The
            // kids array should contain the three instances of PersonImmutable.
            assertArrayEquals(new PersonImmutable[]{jane, jim, joe}, kids);

            // Now modify the kids array itself, all three of the indices have been
            // changed.  However, since the internal state of the kids field in john
            // will not change because a copy of the kids array is provided to the kids
            // field in the constructor.  So even though the kids array changes outside
            // the john PersonImmutable object, the internal state of the kids field will
            // not change as a result.
            kids[0] = jim;
            kids[1] = ann;
            kids[2] = jane;
            assertArrayEquals(new PersonImmutable[]{jim, ann, jane}, kids);

            // Despite the external variable, kids, changing, the internal state of the kids
            // field within the john PersonImmutable object remains unchanged.  Thus, changes
            // to the original object used to initialize the kids field in the john
            // PersonImmutable object do not invoke a side effect on the internal state of
            // the kids field.
            assertArrayEquals(new PersonImmutable[]{jane, jim, joe}, john.getKids());
        }
    }
}
