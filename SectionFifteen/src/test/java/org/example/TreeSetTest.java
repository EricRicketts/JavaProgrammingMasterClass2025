package org.example;

import com.sun.source.tree.Tree;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.example.ContactData.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TreeSetTest {

    NavigableSet<Contact> setOfContacts;

    Comparator<Contact> sortByName = Comparator.comparing(Contact::getFullName);
    Comparator<Contact> sortByAll =
        Comparator.comparing(Contact::getFullName)
            .thenComparing(Contact::getEmail)
            .thenComparing(Contact::getPhoneNumber);

    Contact lucy = new Contact(
        "Lucy",
        "",
        "Van Pelt",
        "lucy_vanpelt@example.com",
        "3294201792"
    );

    Contact robinHood = new Contact(
        "Robin",
        "",
        "Hood",
        "rhood@gmail.com",
        "3694418619"
    );

    Contact daffy = new Contact(
        "Daffy",
        "",
        "Duck",
        "daffy_duck@oracle.com",
        "3694418619"
    );

    Contact daisy = new Contact(
        "Daisy",
        "",
        "Duck",
        "daisy_duck@example.com",
        "5019262756"
    );

    List<Contact> expectedEmails = new ArrayList<>(
        List.of(
            new Contact(
                "Daffy",
                "",
                "Duck",
                "daffy_duck@google.com",
                "7702126011"
            ),
            new Contact(
                "Linus",
                "",
                "Van Pelt",
                "lvpelt2015@gmail.com",
                "4779623907"
            ),
            new Contact(
                "Mickey",
                "",
                "Mouse",
                "mckmouse@gmail.com",
                "4787973175"
            ),
            new Contact(
                "Minnie",
                "",
                "Mouse",
                "minnie@verizon.net",
                "2687635180"
            ),
            new Contact(
                "Robin",
                "",
                "Hood",
                "rhood@gmail.com",
                "3694418619"
            )
        )
    );

    Set<Contact> expectedContactSort = new HashSet<>(
        List.of(
            new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            ),
            new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            ),
            new Contact(
                "Maid",
                "",
                "Marion",
                "maid_marion@example.com",
                "4185438090"
            ),
            new Contact(
                "Mickey",
                "",
                "Mouse",
                "mickey_mouse@example.com",
                "5875302271"
            ),
            new Contact(
                "Minnie",
                "",
                "Mouse",
                "minnie_mouse@example.com",
                "7702126011"
            ),
            new Contact(
                "Robin",
                "",
                "Hood",
                "robin_hood@example.com",
                "4433071473"
            )
        )
    );

    @Nested
    @DisplayName("basic set operations on TreeSet")
    class TestBasicSetOperationsOnTreeSet {

        @Test
        public void testSortContactsByName() {
            NavigableSet<Contact> contactsSortedByName = new TreeSet<>(sortByName);
            contactsSortedByName.addAll(getPhones());

            assertEquals(expectedContactSort, contactsSortedByName);
        }

        @Test
        public void testPrintTheContactNames() {
            String expectedNames = "[Charlie Brown, Lucy Van Pelt, Maid Marion, Mickey Mouse, " +
                "Minnie Mouse, Robin Hood]";
            NavigableSet<String> justNames = new TreeSet<>();
            getPhones().forEach(contact -> justNames.add(contact.getFullName()));

            assertEquals(expectedNames, justNames.toString());
        }

        @Test
        public void testAddEmailContacts() {
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByName);
            fullSet.addAll(getEmails());
            HashSet<Contact> expectedEmailSet = new HashSet<>(expectedEmails);

            assertEquals(expectedEmailSet, fullSet);
        }

        @Test
        public void testBothPhoneAndEmailContacts() {
            List<Contact> fullList = new ArrayList<>(getPhones());
            fullList.addAll(getEmails());
            fullList.sort(sortByName);
            getFullListOfContacts().sort(sortByName);

            assertEquals(getFullListOfContacts(), fullList);
        }

        @Test
        public void testMinMaxFirstAndLastContacts() {
            Contact expectedFirst = new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            );
            Contact expectedLast = new Contact(
                "Robin",
                "",
                "Hood",
                "rhood@gmail.com",
                "3694418619"
            );
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByName);
            fullSet.addAll(getEmails());
            fullSet.addAll(getPhones());

            Contact min = Collections.min(fullSet, sortByName);
            Contact max = Collections.max(fullSet, sortByName);
            Contact first = fullSet.first();
            Contact last = fullSet.last();

            assertEquals(expectedFirst, min);
            assertEquals(expectedFirst, first);
            assertEquals(expectedLast, max);
            assertEquals(expectedLast, last);
        }

        @Test
        public void testFirstAndLastPolling() {
            // Remember when adding to a Set duplicates are not added.
            // In this case equal Contacts are equal on the basis of firstName, middleName, lastName,
            // email and phoneNumber.
            Contact expectedFirst = new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            );
            Contact expectedLast = new Contact(
                "Robin",
                "",
                "Hood",
                "rhood@gmail.com",
                "3694418619"
            );
            List<Contact> finalExpectedList = List.of(
                new Contact(
                    "Daffy",
                    "",
                    "Duck",
                    "daffy_duck@google.com",
                    "7702126011"
                ),
                new Contact(
                    "Linus",
                    "",
                    "Van Pelt",
                    "lvpelt2015@gmail.com",
                    "4779623907"
                ),
                new Contact(
                    "Lucy",
                    "",
                    "Van Pelt",
                    "lucy_vanpelt@example.com",
                    "3294201792"
                ),
                new Contact(
                    "Maid",
                    "",
                    "Marion",
                    "maid_marion@example.com",
                    "4185438090"
                ),
                new Contact(
                    "Mickey",
                    "",
                    "Mouse",
                    "mckmouse@gmail.com",
                    "4787973175"
                ),
                new Contact(
                    "Minnie",
                    "",
                    "Mouse",
                    "minnie@verizon.net",
                    "2687635180"
                )
            );

            NavigableSet<Contact> fullSet = new TreeSet<>(sortByName);
            fullSet.addAll(getEmails());
            fullSet.addAll(getPhones());

            assertEquals(8, fullSet.size());
            Contact firstPoll = fullSet.pollFirst();
            Contact lastPoll = fullSet.pollLast();

            assertEquals(expectedFirst, firstPoll);
            assertEquals(expectedLast, lastPoll);
            assertEquals(6, fullSet.size());

            assertEquals(finalExpectedList, new ArrayList<>(fullSet));
        }

        @Test
        public void testFloorAndCeilingMethods() {
            /*
                ceiling(E e): Returns the least element in the set that is greater than or equal to the given element.  It returns null if no such element exists.

                floor(E e): Returns the greatest element in the set that is less than or equal
                to the given element.  It returns null if no such element exists.

               This is the list after the getEmails() and getPhones() have been added:

                Charlie,"",Brown,charlie_brown@example.com,(587) 530-2271
                Daffy,"",Duck,daffy_duck@google.com,(770) 212-6011
                Linus,"",Van Pelt,lvpelt2015@gmail.com,(477) 962-3907
                Lucy,"",Van Pelt,lucy_vanpelt@example.com,(329) 420-1792
                Maid,"",Marion,maid_marion@example.com,(418) 543-8090
                Mickey,"",Mouse,mckmouse@gmail.com,(478) 797-3175
                Minnie,"",Mouse,minnie@verizon.net,(268) 763-5180
                Robin,"",Hood,rhood@gmail.com,(369) 441-8619
            */
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByAll);
            fullSet.addAll(getEmails());
            fullSet.addAll(getPhones());

            Contact expectedFloor = new Contact(
                "Daffy",
                "",
                "Duck",
                "daffy_duck@google.com",
                "7702126011"
            );
            Contact expectedCeiling = new Contact(
                "Linus",
                "",
                "Van Pelt",
                "lvpelt2015@gmail.com",
                "4779623907"
            );

            /*
                Linus is the ceiling because he is the least element in the set, that is
                lowest down in a sorted set that is greater than the argument passed in.
            */
            /*
                Daffy is the floor because he is the greatest element in the set, that is
                highest up in a sorted set that is less than the argument passed in.

                Daffy in the set is less than the argument passed in because the email
                is @oracle.com of Daffy in the set comes after the email of @google.com
                of the argument passed in.
            */
            Contact ceiling = fullSet.ceiling(getDaffy());
            Contact floor = fullSet.floor(getDaffy());

            assertEquals(expectedCeiling, ceiling);
            assertEquals(expectedFloor, floor);
        }

        @Test
        public void testLowerAndHigherMethods() {
            /*
                The higher and lower methods differ from the ceiling and floor methods
                in that the return is either strictly greater than or strictly lower
                than the argument, so equality with the argument passed in is not
                a possible return value.
            */
            Contact expectedFloor = new Contact(
                "Daffy",
                "",
                "Duck",
                "daffy_duck@google.com",
                "7702126011"
            );
            Contact expectedCeiling = new Contact(
                "Linus",
                "",
                "Van Pelt",
                "lvpelt2015@gmail.com",
                "4779623907"
            );
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByAll);
            fullSet.addAll(getEmails());
            fullSet.addAll(getPhones());

            Contact higher = fullSet.higher(getDaffy());
            Contact lower = fullSet.lower(getDaffy());

            assertEquals(expectedCeiling, higher);
            assertEquals(expectedFloor, lower);
        }

        @Test
        public void testCeilingAndFloorWithDifferentArguments() {
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByAll);
            fullSet.addAll(getEmails());
            fullSet.addAll(getPhones());

            Contact ceiling = fullSet.ceiling(getDaisy());
            Contact floor = fullSet.floor(getDaisy());
        }
    }

    @Nested
    @DisplayName("test head set methods")
    class TestHeadSetMethods {

        @Test
        public void testHeadSetMethodWithOneArgumentAndFalseAsSecondArgument() {
            SortedSet<Contact> expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Charlie",
                        "",
                        "Brown",
                        "charlie_brown@example.com",
                        "5875302271"
                    ),
                    new Contact(
                        "Daffy",
                        "",
                        "Duck",
                        "daffy_duck@google.com",
                        "7702126011"
                    ),
                    new Contact(
                        "Linus",
                        "",
                        "Van Pelt",
                        "lvpelt2015@gmail.com",
                        "4779623907"
                    )
                )
            );
            Contact contact = new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            );
            NavigableSet<Contact> setOfContacts =
                new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> headSet = setOfContacts.headSet(contact);
            assertEquals(expected, headSet);

            headSet = setOfContacts.headSet(contact, false);
            assertEquals(expected, headSet);
        }
    }

    @Test
    public void testHeadSetMethodWithOneArgumentAndTrueAsSecondArgument() {
        SortedSet<Contact> expected = new TreeSet<>(
            List.of(
                new Contact(
                    "Charlie",
                    "",
                    "Brown",
                    "charlie_brown@example.com",
                    "5875302271"
                ),
                new Contact(
                    "Daffy",
                    "",
                    "Duck",
                    "daffy_duck@google.com",
                    "7702126011"
                ),
                new Contact(
                    "Linus",
                    "",
                    "Van Pelt",
                    "lvpelt2015@gmail.com",
                    "4779623907"
                ),
                new Contact(
                    "Lucy",
                    "",
                    "Van Pelt",
                    "lucy_vanpelt@example.com",
                    "3294201792"
                )
            )
        );
        Contact contact = new Contact(
            "Lucy",
            "",
            "Van Pelt",
            "lucy_vanpelt@example.com",
            "3294201792"
        );
        setOfContacts = new TreeSet<>(sortByAll);
        setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

        SortedSet<Contact> headSet = setOfContacts.headSet(contact, true);
        assertEquals(expected, headSet);
    }

    @Nested
    @DisplayName("test tail set methods")
    class TestTailSetMethods {

        @Test
        public void testTailSetMethodWithOneArgumentAndTrueAsSecondArgument() {
            SortedSet expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Lucy",
                        "",
                        "Van Pelt",
                        "lucy_vanpelt@example.com",
                        "3294201792"
                    ),
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    ),
                    new Contact(
                        "Robin",
                        "",
                        "Hood",
                        "rhood@gmail.com",
                        "3694418619"
                    )
                )
            );
            Contact contact = new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            );
            // Tail set is inclusive by default
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> tailSet = setOfContacts.tailSet(contact);
            assertEquals(expected, tailSet);

            tailSet = setOfContacts.tailSet(contact, true);
            assertEquals(expected, tailSet);
        }

        @Test
        public void testTailSetMethodWithOneArgumentAndFalseAsSecondArgument() {
            SortedSet expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    ),
                    new Contact(
                        "Robin",
                        "",
                        "Hood",
                        "rhood@gmail.com",
                        "3694418619"
                    )
                )
            );
            Contact contact = new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            );
            // Tail set is inclusive by default
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> tailSet = setOfContacts.tailSet(contact, false);
            assertEquals(expected, tailSet);
        }
    }

    @Nested
    @DisplayName("test subset method on sets")
    class TestSubSetMethodOnSets {

        @Test
        public void TestTwoElementNoBooleans() {
            SortedSet<Contact> expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Lucy",
                        "",
                        "Van Pelt",
                        "lucy_vanpelt@example.com",
                        "3294201792"
                    ),
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    )
                )
            );
            /*
                In the case of the subSet method, the fromElement is inclusive if not
                otherwise specified, so the fromElement in this case, lucy, will be
                part of the subSet output.
            */
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> subSet = setOfContacts.subSet(lucy, robinHood);
            assertEquals(expected, subSet);
        }

        @Test
        public void TestTwoElementsAndIdenticalBooleans() {
            SortedSet<Contact> firstExpected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Lucy",
                        "",
                        "Van Pelt",
                        "lucy_vanpelt@example.com",
                        "3294201792"
                    ),
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    ),
                    new Contact(
                        "Robin",
                        "",
                        "Hood",
                        "rhood@gmail.com",
                        "3694418619"
                    )
                )
            );
            SortedSet<Contact> secondExpected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    )
                )
            );
            /*
                In the case of the subSet method, the fromElement is inclusive if not
                otherwise specified, so the fromElement in this case, lucy, will be
                part of the subSet output.
            */
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> subSet = setOfContacts.subSet(
                lucy, true, robinHood, true
            );
            assertEquals(firstExpected, subSet);

            subSet = setOfContacts.subSet(lucy, false, robinHood, false);
            assertEquals(secondExpected, subSet);
        }

        @Test
        public void testFromElementTrueAndToElementFalse() {
            SortedSet<Contact> expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Lucy",
                        "",
                        "Van Pelt",
                        "lucy_vanpelt@example.com",
                        "3294201792"
                    ),
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    )
                )
            );
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> subSet = setOfContacts.subSet(
                lucy, true, robinHood, false
            );

            assertEquals(expected, subSet);
        }

        @Test
        public void testFromElementFalseAndToElementTrue() {
            SortedSet<Contact> expected = new TreeSet<>(
                List.of(
                    new Contact(
                        "Maid",
                        "",
                        "Marion",
                        "maid_marion@example.com",
                        "4185438090"
                    ),
                    new Contact(
                        "Mickey",
                        "",
                        "Mouse",
                        "mckmouse@gmail.com",
                        "4787973175"
                    ),
                    new Contact(
                        "Minnie",
                        "",
                        "Mouse",
                        "minnie@verizon.net",
                        "2687635180"
                    ),
                    new Contact(
                        "Robin",
                        "",
                        "Hood",
                        "rhood@gmail.com",
                        "3694418619"
                    )
                )
            );
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(getFullListOfContactsWithoutDuplicates());

            SortedSet<Contact> subSet = setOfContacts.subSet(
                lucy, false, robinHood, true
            );

            assertEquals(expected, subSet);
        }
    }

    @Nested
    @DisplayName("test tree set for ascending and descending returns")
    class TestTreeSetForAscendingAndDescendingReturns {

        @Test
        public void testTreeSetAutomaticallySortsByAscendingOrder() {
            List<Contact> fullListOfContacts = ContactData.getFullListOfContacts();
            fullListOfContacts.sort(sortByAll); // This is a List<Contact>
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(fullListOfContacts);

            assertEquals(new TreeSet<>(fullListOfContacts), setOfContacts);
        }

        @Test
        public void testTreeSetInDescendingOrder() {
            List<Contact> fullListOfContacts = ContactData.getFullListOfContacts();
            fullListOfContacts.sort(sortByAll);
            setOfContacts = new TreeSet<>(sortByAll);
            setOfContacts.addAll(fullListOfContacts);

            Collections.reverse(fullListOfContacts);
            assertEquals(new TreeSet<>(fullListOfContacts), setOfContacts.descendingSet());
        }
    }
}