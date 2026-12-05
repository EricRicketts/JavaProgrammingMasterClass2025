package org.example;

import com.sun.source.tree.Tree;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TreeSetTest {

    Comparator<Contact> sortByName = Comparator.comparing(Contact::getFullName);
    List<Contact> fullListOfContacts = new ArrayList<>(
        List.of(
            new Contact(
                "Maid",
                "",
                "Marion",
                "maid_marion@example.com",
                "4185438090"
            ),
            new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            ),
            new Contact(
                "Mickey",
                "",
                "Mouse",
                "mickey_mouse@example.com",
                "5875302271"
            ),
            new Contact(
                "Robin",
                "",
                "Hood",
                "robin_hood@example.com",
                "4433071473"
            ),
            new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            ),
            new Contact(
                "Minnie",
                "",
                "Mouse",
                "minnie_mouse@example.com",
                "7702126011"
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
                "Mickey",
                "",
                "Mouse",
                "mckmouse@gmail.com",
                "4787973175"
            ),
            new Contact(
                "Mickey",
                "",
                "Mouse",
                "micky1@aws.com",
                "9489146246"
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
    List<Contact> emails = new ArrayList<>(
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
                "Mickey",
                "",
                "Mouse",
                "micky1@aws.com",
                "9489146246"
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
    List<Contact> phones = new ArrayList<>(
        List.of(
            new Contact(
                "Maid",
                "",
                "Marion",
                "maid_marion@example.com",
                "4185438090"
            ),
            new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            ),
            new Contact(
                "Mickey",
                "",
                "Mouse",
                "mickey_mouse@example.com",
                "5875302271"
            ),
            new Contact(
                "Robin",
                "",
                "Hood",
                "robin_hood@example.com",
                "4433071473"
            ),
            new Contact(
                "Lucy",
                    "",
                    "Van Pelt",
                    "lucy_vanpelt@example.com",
                    "3294201792"
            ),
            new Contact(
                "Minnie",
                "",
                "Mouse",
                "minnie_mouse@example.com",
                "7702126011"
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
            contactsSortedByName.addAll(phones);

            assertEquals(expectedContactSort, contactsSortedByName);
        }

        @Test
        public void testPrintTheContactNames() {
            String expectedNames = "[Charlie Brown, Lucy Van Pelt, Maid Marion, Mickey Mouse, " +
                "Minnie Mouse, Robin Hood]";
            NavigableSet<String> justNames = new TreeSet<>();
            phones.forEach(contact -> justNames.add(contact.getFullName()));

            assertEquals(expectedNames, justNames.toString());
        }

        @Test
        public void testAddEmailContacts() {
            NavigableSet<Contact> fullSet = new TreeSet<>(sortByName);
            fullSet.addAll(emails);
            HashSet<Contact> expectedEmailSet = new HashSet<>(expectedEmails);

            assertEquals(expectedEmailSet, fullSet);
        }

        @Test
        public void testBothPhoneAndEmailContacts() {
            List<Contact> fullList = new ArrayList<>(phones);
            fullList.addAll(emails);
            fullList.sort(sortByName);
            fullListOfContacts.sort(sortByName);

            assertEquals(fullListOfContacts, fullList);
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
            fullSet.addAll(emails);
            fullSet.addAll(phones);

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
            fullSet.addAll(emails);
            fullSet.addAll(phones);

            assertEquals(8, fullSet.size());
            Contact firstPoll = fullSet.pollFirst();
            Contact lastPoll = fullSet.pollLast();

            assertEquals(expectedFirst, firstPoll);
            assertEquals(expectedLast, lastPoll);
            assertEquals(6, fullSet.size());

            assertEquals(finalExpectedList, new ArrayList<>(fullSet));
        }

    }
}
