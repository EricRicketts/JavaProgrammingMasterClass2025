package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonTest {

    private Person jane, jim, joe, john;
    private String expected;

    @BeforeEach
    public void setUp() {
        jane = new Person("Jane", "01/01/1930");
        jim = new Person("Jim", "02/02/1932");
        joe = new Person("Joe", "03/03/1934");

        Person[] johnsKids = new Person[]{jane, jim, joe};
        john = new Person("John", "05/05/1900", johnsKids);
    }

    @Nested
    @DisplayName("test john data three argument constructor")
    class TestJohnDataThreeArgumentConstructor {

        @Test
        public void testJohnDataThreeArgumentConstructor() {
            expected = "John, Date of Birth = 05/05/1900, kids = Jane, Jim, Joe";
            assertEquals(expected, john.toString());
        }
    }

    @Nested
    @DisplayName("test side effects on person class")
    class TestSideEffectsOnPersonClass {

        @Test
        public void testSideEffectOnPersonClass() {
            john.setKids(new Person[]{new Person("Ann", "04/04/1930")});
            expected = "John, Date of Birth = 05/05/1900, kids = Ann";
            // John's kids have been completely changed.  From an array of kids to
            // Ann and then Jim.
            assertEquals(expected, john.toString());
            Person[] kids = john.getKids();
            kids[0] = jim;
            expected = "John, Date of Birth = 05/05/1900, kids = Jim";
            assertEquals(expected, john.toString());
            // Setting the kids local variable to null will not change the state of the Person
            // object John.
            kids = null;
            assertEquals(expected, john.toString());
            // In order to change the state of the Person variable John, I need to be explicit and change its
            // state through a setter, which does give me some control over the state of the object.
            john.setKids(kids);
            expected = "John, Date of Birth = 05/05/1900, kids = N/A";
            assertEquals(expected, john.toString());
        }

        @Test
        public void testChangeKidsFieldDirectly() {
        }
    }

}
