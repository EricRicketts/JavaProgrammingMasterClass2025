package org.example;

import com.sun.source.tree.Tree;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TreeSetTest {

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
            Comparator<Contact> sortByName = Comparator.comparing(Contact::getFullName);
            NavigableSet<Contact> contactsSortedByName = new TreeSet(sortByName);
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
    }
}
