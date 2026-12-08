package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.example.ContactData.getFullListOfContacts;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstMapTest {

    @Nested
    @DisplayName("test first map instance")
    class TestFirstMapInstance {

        Contact contactFirstDuplicate, contactSecondDuplicate, contactThirdDuplicate,
        contactLastDuplicate;

        private List<Contact> remainingContactsAfterMapConverstion = new ArrayList<>(
            List.of(
                new Contact(
                    "Lucy",
                    "",
                    "Van Pelt",
                    "lucy_vanpelt@example.com",
                    "3294201792"
                ),
                new Contact(
                    "Linus",
                    "",
                    "Van Pelt",
                    "lvpelt2015@gmail.com",
                    "4779623907"
                ),
                new Contact(
                    "Minnie",
                    "",
                    "Mouse",
                    "minnie@verizon.net",
                    "2687635180"
                ),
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
                    "Robin",
                    "",
                    "Hood",
                    "rhood@gmail.com",
                    "3694418619"
                ),
                new Contact(
                    "Daffy",
                    "",
                    "Duck",
                    "daffy_duck@google.com",
                    "7702126011"
                ),
                new Contact(
                    "Mickey",
                    "",
                    "Mouse",
                    "mickey_mouse@example.com",
                    "5875302271"
                )
            )
        );

        private Map<String, Contact> expectedMap = new HashMap<>();

        @BeforeEach
        public void setUp() {
            contactFirstDuplicate = getFullListOfContacts().getFirst();
            contactSecondDuplicate = getFullListOfContacts().get(1);
            contactThirdDuplicate = getFullListOfContacts().get(2);
            contactLastDuplicate = getFullListOfContacts().getLast();

            for(int index = 0; index < remainingContactsAfterMapConverstion.size(); index+=1) {
                Contact currentContact = remainingContactsAfterMapConverstion.get(index);
                String name = currentContact.getFullName();
                expectedMap.put(name, currentContact);
            }
        }

        @Test
        public void testGetInitialMapOfAllContacts() {
            // Full list of contacts has 12 arguments
            List<Contact> allContacts = getFullListOfContacts();
            assertEquals(12, allContacts.size());
            Collections.addAll(
                allContacts,
                contactFirstDuplicate,
                contactSecondDuplicate,
                contactThirdDuplicate,
                contactLastDuplicate
            );
            assertEquals(16, allContacts.size());

            /*
                Note there are 16 contacts, 4 Mickey Mouse, so only one remains,
                there are two Charlie Brown, so only one remains, there are 2 Maid
                Marion, so only 1 remains, and finally that are 3 Robin Hood so only
                one remains.  To begin with we had 2 Minnie Mouse.  So the final
                removal count is (3 + 1 + 1 + 2 + 1) = 8.  This means the Map
                should have a total of 8 elements.
            */
            Map<String, Contact> contacts = new HashMap<>();
            for (Contact contact : allContacts) {
                contacts.put(contact.getFullName(), contact);
            }
            assertEquals(8, contacts.size());
            assertEquals(expectedMap, contacts);
        }

        @Test
        public void testGetContactsFromMap() {
            Contact expectedFirstContact =  new Contact(
                "Lucy",
                "",
                "Van Pelt",
                "lucy_vanpelt@example.com",
                "3294201792"
            );
            Contact expectedSecondContact = new Contact(
                "Charlie",
                "",
                "Brown",
                "charlie_brown@example.com",
                "5875302271"
            );

            assertEquals(expectedMap.get("Lucy Van Pelt"), expectedFirstContact);
            assertEquals(expectedMap.get("Charlie Brown"), expectedSecondContact);
        }
    }
}
