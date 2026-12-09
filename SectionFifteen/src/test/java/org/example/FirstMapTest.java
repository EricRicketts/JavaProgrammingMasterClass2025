package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.example.ContactData.getFullListOfContacts;
import static org.junit.jupiter.api.Assertions.*;

public class FirstMapTest {

        private void populateMap(List<Contact> list, Map<String, Contact> map) {
            for (int index = 0; index < list.size(); index+=1) {
                Contact contact = list.get(index);
                String contactName = contact.getFullName();
                map.put(contactName, contact);
            }
        }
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

        for (int index = 0; index < remainingContactsAfterMapConverstion.size(); index += 1) {
            Contact currentContact = remainingContactsAfterMapConverstion.get(index);
            String name = currentContact.getFullName();
            expectedMap.put(name, currentContact);
        }
    }

    @Nested
    @DisplayName("test basic Map functionality")
    class TestBasicMapFunctionality {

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
            Contact expectedFirstContact = new Contact(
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

        @Test
        public void testPrintOutAllMapKeysAndValues() {
            String expectedString = """
                Key: Lucy Van Pelt Value: Contact Name: Lucy Van Pelt; Email: lucy_vanpelt@example.com; Phone Number: (329) 420-1792
                Key: Linus Van Pelt Value: Contact Name: Linus Van Pelt; Email: lvpelt2015@gmail.com; Phone Number: (477) 962-3907
                Key: Minnie Mouse Value: Contact Name: Minnie Mouse; Email: minnie@verizon.net; Phone Number: (268) 763-5180
                Key: Maid Marion Value: Contact Name: Maid Marion; Email: maid_marion@example.com; Phone Number: (418) 543-8090
                Key: Charlie Brown Value: Contact Name: Charlie Brown; Email: charlie_brown@example.com; Phone Number: (587) 530-2271
                Key: Robin Hood Value: Contact Name: Robin Hood; Email: rhood@gmail.com; Phone Number: (369) 441-8619
                Key: Daffy Duck Value: Contact Name: Daffy Duck; Email: daffy_duck@google.com; Phone Number: (770) 212-6011
                Key: Mickey Mouse Value: Contact Name: Mickey Mouse; Email: mickey_mouse@example.com; Phone Number: (587) 530-2271
                """;
            List<String> expectedStringList = Arrays.asList(expectedString.split("\n"));
            StringBuilder stringBuilder = new StringBuilder();
            expectedMap.forEach((k, v) -> {
                stringBuilder.append("Key: ").append(k).append(" Value: ").append(v).append("\n");
            });

            for (int index = 0; index < expectedStringList.size(); index += 1) {
                String currentString = expectedStringList.get(index);
                assertTrue(stringBuilder.toString().contains(currentString));
            }
        }
    }

    @Nested
    @DisplayName("test compute methods on Maps")
    class TestComputeMethodsOnMap {

        @Test
        public void testComputeMethodOnMapsUpdateKey() {
            // The compute method used to update the key on a map element.

            assertEquals(8, expectedMap.size());
            Contact oldContact = expectedMap.get("Charlie Brown");
            expectedMap.compute("CHARLIE BROWN", (k, v) -> oldContact);

            assertEquals(9, expectedMap.size());
            Contact contact = expectedMap.get("CHARLIE BROWN");
            assertEquals("Charlie Brown", contact.getFullName());
            assertEquals("charlie_brown@example.com", contact.getEmail());
        }

        @Test
        public void testComputeMethodIfPresentReturnsNull() {

            Contact presentContact = expectedMap.computeIfPresent(
                "Buster Douglas",
                (k, v) -> {
                    v.setEmail("buster_douglas@verizon.net");
                    return v;
                });

            assertNull(presentContact);
        }

        @Test
        public void testComputeMethodIfPresentReturnsValue() {
            assertEquals(8, expectedMap.size());
            Contact presentContact =
                expectedMap.computeIfPresent("Robin Hood", (k, v) -> {
                    v.setEmail("robin_hood@aws1234.com");
                    v.setPhoneNumber("3694418620");

                    return v;
                });

            assertEquals(8, expectedMap.size());
            assertEquals("robin_hood@aws1234.com", presentContact.getEmail());
            assertEquals("(369) 441-8620", presentContact.getPhoneNumber());
            assertEquals(expectedMap.get("Robin Hood"), presentContact);
        }
    }

    @Nested
    @DisplayName("test replace methods on map")
    class TestReplaceMethodsOnMap {

        @Test
        public void testReplaceKeyOnSingleEntry() {
            // In order to change a key in Java one must first delete the current entry
            // and then put a new entry into the Map with a different key.
            assertEquals(8, expectedMap.size());
            Contact minnieMouse = expectedMap.remove("Minnie Mouse");

            assertEquals(7, expectedMap.size());
            expectedMap.put("Maxie Mouse", minnieMouse);

            assertEquals(8, expectedMap.size());
            assertEquals(minnieMouse, expectedMap.get("Maxie Mouse"));
        }

        @Test
        public void testReplaceAllOnCurrentMap() {
            assertEquals(8, expectedMap.size());
            for (Map.Entry<String, Contact> entry : expectedMap.entrySet()) {
                assertEquals("", entry.getValue().getMiddleName());
            }
            expectedMap.replaceAll((k, v) -> {
                v.setMiddleName("FooBar");

                return v;
            });

            assertEquals(8, expectedMap.size());
            for (Map.Entry<String, Contact> entry : expectedMap.entrySet()) {
                assertEquals("FooBar", entry.getValue().getMiddleName());
            }
        }
    }

    @Nested
    @DisplayName("test keySet, values and entrySet")
    class TestKeySetValuesAndEntrySet {


        @BeforeEach
        public void setUp() {
            populateMap(remainingContactsAfterMapConverstion, expectedMap);
        }

        @Test
        public void testGetKeySetFromContacts() {
            Set<String> expectedKeys = new HashSet<>(
                Arrays.asList(
                    "Lucy Van Pelt",
                    "Linus Van Pelt",
                    "Minnie Mouse",
                    "Maid Marion",
                    "Charlie Brown",
                    "Mickey Mouse",
                    "Robin Hood",
                    "Daffy Duck"
                )
            );

            Set<String> mapKeys = expectedMap.keySet();
            assertEquals(expectedKeys, mapKeys);
        }

        @Test
        public void testGetValuesSetFromContacts() {
            Set<Contact> expectedValues = new HashSet<>(
                Arrays.asList(
                    remainingContactsAfterMapConverstion.get(0),
                    remainingContactsAfterMapConverstion.get(1),
                    remainingContactsAfterMapConverstion.get(2),
                    remainingContactsAfterMapConverstion.get(3),
                    remainingContactsAfterMapConverstion.get(4),
                    remainingContactsAfterMapConverstion.get(5),
                    remainingContactsAfterMapConverstion.get(6),
                    remainingContactsAfterMapConverstion.get(7)
                )
            );

            Collection<Contact> mapValuesCollection = expectedMap.values();
            assertEquals(expectedValues, new HashSet<>(mapValuesCollection));
        }

        @Test
        public void testGetEntrySetFromContacts() {
            Set<Map.Entry<String, Contact>> expectedEntrySet = Set.of(
                Map.entry(
                    remainingContactsAfterMapConverstion.get(0).getFullName(),
                    remainingContactsAfterMapConverstion.get(0)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(1).getFullName(),
                    remainingContactsAfterMapConverstion.get(1)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(2).getFullName(),
                    remainingContactsAfterMapConverstion.get(2)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(3).getFullName(),
                    remainingContactsAfterMapConverstion.get(3)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(4).getFullName(),
                    remainingContactsAfterMapConverstion.get(4)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(5).getFullName(),
                    remainingContactsAfterMapConverstion.get(5)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(6).getFullName(),
                    remainingContactsAfterMapConverstion.get(6)
                ),
                Map.entry(
                    remainingContactsAfterMapConverstion.get(7).getFullName(),
                    remainingContactsAfterMapConverstion.get(7)
                )
            );

            Set<Map.Entry<String, Contact>> entrySet = expectedMap.entrySet();
            assertEquals(expectedEntrySet, entrySet);
        }
    }

    @Nested
    @DisplayName("test additional methods on keySet")
    class TestAdditionalMethodsOnKeySet {

        Set<String> keys, copyOfKeys;

        @BeforeEach
        public void setUp() {
            populateMap(remainingContactsAfterMapConverstion, expectedMap);
            keys = expectedMap.keySet();
            copyOfKeys = new TreeSet<>(keys);
        }

        @Test
        public void testFindingAKeyWithinASetOfKeys() {
            assertTrue(keys.contains("Charlie Brown"));
            assertFalse(keys.contains("Fred Smith"));
        }

        @Test
        public void testRemoveAKeyFromAKeySet() {
            assertTrue(keys.contains("Daffy Duck"));
            assertEquals(8, keys.size());
            assertEquals(8, expectedMap.size());

            // Removing a key from a keySet also removes the key from the
            // Map backing the keySet, this makes sense as a Map consists
            // of a key value pair.
            keys.remove("Daffy Duck");
            assertFalse(keys.contains("Daffy Duck"));
            assertEquals(7, keys.size());
            assertEquals(7, expectedMap.size());
        }

        @Test
        public void testRemoveFromCopyOfKeysDoesNotRemoveFromMapBackingTheKeys() {
            assertTrue(copyOfKeys.contains("Daffy Duck"));
            assertEquals(8, copyOfKeys.size());
            assertEquals(8, expectedMap.size());

            copyOfKeys.remove("Daffy Duck");
            assertFalse(copyOfKeys.contains("Daffy Duck"));
            assertEquals(7, copyOfKeys.size());
            assertEquals(8, expectedMap.size());
        }

        @Test
        public void testRemoveMoreThanOneItemFromKeySet() {
            assertEquals(8, keys.size());
            assertEquals(8, expectedMap.size());

            keys.removeAll(List.of("Daffy Duck", "Charlie Brown", "Maid Marion"));
            assertEquals(5, keys.size());
            assertEquals(5, expectedMap.size());
        }

        @Test
        public void testRetainItemsFromTheKeySet() {
            assertEquals(8, keys.size());
            assertEquals(8, expectedMap.size());

            keys.retainAll(List.of("Minnie Mouse", "Lucy Van Pelt"));
            assertEquals(2, keys.size());
            assertEquals(2, expectedMap.size());
        }
    }
}
// containsKey and pass keyset to tree set to alphabatize then remove from the tree set