package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SetIntersectionUnionAndDifferenceTest {

    final Set<Contact> firstSet = new HashSet<>(
        List.of(
            new Contact(
                "John",
                "Wright",
                "Doe",
                "john_doe@example.com",
                "4185438090"
            ),
            new Contact(
                "Sam",
                "Mild",
                "Altman",
                "sam_atlman@google.com",
                "5875302271"
            ),
            new Contact(
                "William",
                "Fall",
                "Anderson",
                "will_anderson@example.com",
                "4047241937"
            ),
            new Contact(
                "Mary",
                "Shelby",
                "Johnson",
                "mary_johnson@meta.com",
                "4433071473"
            ),
            new Contact(
                "Patricia",
                "Olga",
                "Brown",
                "patricia_brown@cinteot.com",
                "3294201792"
            ),
            new Contact(
                "Sandra",
                "Orwell",
                "Simpson",
                "sandra_simpson@oracle.com",
                "2687635180"
            )
        )
    );

    final Set<Contact> secondSet = new HashSet<>(
        List.of(
            new Contact(
                "Charles",
                "Joiner",
                "Taylor",
                "charles_taylor@amazon.com",
                "7702126011"
            ),
            new Contact(
                "William",
                "Fall",
                "Anderson",
                "will_anderson@example.com",
                "4047241937"
            ),
            new Contact(
                "Cathy",
                "Bounce",
                "Harris",
                "cathy_harris@meta.com",
                "3425368964"
            ),
            new Contact(
                "Sandra",
                "Orwell",
                "Simpson",
                "sandra_simpson@oracle.com",
                "2687635180"
            ),
            new Contact(
                "Daniel",
                "Dot",
                "Moore",
                "daniel_moore@ibm.com",
                "4735227496"
            ),
            new Contact(
                "David",
                "Seek",
                "Miller",
                "david_miller@digital.com",
                "3694418619"
            )
        )
    );

    Set<Contact> expectedIntersection = new HashSet<>(
        List.of(
            new Contact(
                "William",
                "Fall",
                "Anderson",
                "will_anderson@example.com",
                "4047241937"
            ),
            new Contact(
                "Sandra",
                "Orwell",
                "Simpson",
                "sandra_simpson@oracle.com",
                "2687635180"
            )
        )
    );

    Set<Contact> expectedAsymmetricUnion = new HashSet<>(
        List.of(
            new Contact(
                "John",
                "Wright",
                "Doe",
                "john_doe@example.com",
                "4185438090"
            ),
            new Contact(
                "Sam",
                "Mild",
                "Altman",
                "sam_atlman@google.com",
                "5875302271"
            ),
            new Contact(
                "William",
                "Fall",
                "Anderson",
                "will_anderson@example.com",
                "4047241937"
            ),
            new Contact(
                "Mary",
                "Shelby",
                "Johnson",
                "mary_johnson@meta.com",
                "4433071473"
            ),
            new Contact(
                "Patricia",
                "Olga",
                "Brown",
                "patricia_brown@cinteot.com",
                "3294201792"
            ),
            new Contact(
                "Sandra",
                "Orwell",
                "Simpson",
                "sandra_simpson@oracle.com",
                "2687635180"
            ),
            new Contact(
                "Charles",
                "Joiner",
                "Taylor",
                "charles_taylor@amazon.com",
                "7702126011"
            ),
            new Contact(
                "Cathy",
                "Bounce",
                "Harris",
                "cathy_harris@meta.com",
                "3425368964"
            ),
            new Contact(
                "Daniel",
                "Dot",
                "Moore",
                "daniel_moore@ibm.com",
                "4735227496"
            ),
            new Contact(
                "David",
                "Seek",
                "Miller",
                "david_miller@digital.com",
                "3694418619"
            )
        )
    );

    Set<Contact> expectedSymmetricUnion = new HashSet<>(
        List.of(
            new Contact(
                "John",
                "Wright",
                "Doe",
                "john_doe@example.com",
                "4185438090"
            ),
            new Contact(
                "Sam",
                "Mild",
                "Altman",
                "sam_atlman@google.com",
                "5875302271"
            ),
            new Contact(
                "Mary",
                "Shelby",
                "Johnson",
                "mary_johnson@meta.com",
                "4433071473"
            ),
            new Contact(
                "Patricia",
                "Olga",
                "Brown",
                "patricia_brown@cinteot.com",
                "3294201792"
            ),
            new Contact(
                "Charles",
                "Joiner",
                "Taylor",
                "charles_taylor@amazon.com",
                "7702126011"
            ),
            new Contact(
                "Cathy",
                "Bounce",
                "Harris",
                "cathy_harris@meta.com",
                "3425368964"
            ),
            new Contact(
                "Daniel",
                "Dot",
                "Moore",
                "daniel_moore@ibm.com",
                "4735227496"
            ),
            new Contact(
                "David",
                "Seek",
                "Miller",
                "david_miller@digital.com",
                "3694418619"
            )
        )
    );

    Set<Contact> expectedDifference = new HashSet<>(
        List.of(
            new Contact(
                "John",
                "Wright",
                "Doe",
                "john_doe@example.com",
                "4185438090"
            ),
            new Contact(
                "Sam",
                "Mild",
                "Altman",
                "sam_atlman@google.com",
                "5875302271"
            ),
            new Contact(
                "Mary",
                "Shelby",
                "Johnson",
                "mary_johnson@meta.com",
                "4433071473"
            ),
            new Contact(
                "Patricia",
                "Olga",
                "Brown",
                "patricia_brown@cinteot.com",
                "3294201792"
            )
        )
    );

    @Nested
    @DisplayName("test intersection, union and difference of the two sets")
    class TestIntersectionUnionAndDifferenceBetweenTwoSets {


        @Test
        public void testIntersectionOfTwoSets() {
            firstSet.retainAll(secondSet);

            assertEquals(expectedIntersection, firstSet);
        }

        @Test
        public void testUnionOfTwoSets() {
            firstSet.addAll(secondSet);

            assertEquals(expectedAsymmetricUnion, firstSet);
        }

        @Test
        public void testAsymmetricDifferenceOfTwoSets() {
            firstSet.removeAll(secondSet);

            assertEquals(expectedDifference, firstSet);
        }

        @Test
        public void testSymmetricDifferenceOfTwoSets() {
            Set<Contact> unionFirstAndSecondSets = new HashSet<>();
            unionFirstAndSecondSets.addAll(firstSet);
            unionFirstAndSecondSets.addAll(secondSet);

            unionFirstAndSecondSets.removeAll(expectedIntersection);

            assertEquals(expectedSymmetricUnion, unionFirstAndSecondSets);
        }
    }
}
