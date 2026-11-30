package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ContactListTest {

    private Set<Contact> createSetFromEmailAddresses(String emailData) {
        Set<Contact> contactSetGeneratedByEmailAddresses = new HashSet<>();
        String[] contactsAndEmails = emailData.split("\\n");
        for (String contactAndEmail : contactsAndEmails) {
            String[] dataForContactAndEmail = contactAndEmail.split(",");
            String contactName = dataForContactAndEmail[0].trim();
            String contactEmail = dataForContactAndEmail[1].trim();

            String[] firstAndLastNames = contactName.split("\\s+", 2);
            String firstName = firstAndLastNames[0];
            String lastName = firstAndLastNames[1];

            Contact createdContactFromEmail = Contact.withEmail(
                firstName,
                "",
                lastName,
                contactEmail
            );
            contactSetGeneratedByEmailAddresses.add(createdContactFromEmail);
        }
        return contactSetGeneratedByEmailAddresses;
    }

    private Set<Contact> createSetFromPhoneNumbers(String phoneData) {
        Set<Contact> contactSetGeneratedByPhoneNumbers = new HashSet<>();
        String[] contactsAndPhoneNumbers = phoneData.split("\\n");
        for (String contactAndPhoneNumber : contactsAndPhoneNumbers) {
            String[] dataForContactAndPhoneNumber = contactAndPhoneNumber.split(",");
            String contactName = dataForContactAndPhoneNumber[0].trim();
            String contactPhoneNumber = dataForContactAndPhoneNumber[1].trim();

            String[] firstAndLastNames = contactName.split("\\s+", 2);
            String firstName = firstAndLastNames[0];
            String lastName = firstAndLastNames[1];

            Contact createdContactFromPhoneNumber = Contact.withPhone(
                firstName,
                "",
                lastName,
                contactPhoneNumber
            );
            contactSetGeneratedByPhoneNumbers.add(createdContactFromPhoneNumber);
        }
        return contactSetGeneratedByPhoneNumbers;
    }

    private final String PHONE_DATA_FIRST = """
        Charlie Brown, 3334445555
        Maid Marion, 9055465021
        Mickey Mouse, 9998887777
        Mickey Mouse, 9759998212
        Minnie Mouse, 4567805666
        Robin Hood, 5647893000
        Robin Hood, 7899028222
        Lucy Van Pelt, 9759998212
        Mickey Mouse, 9998887777
        """;

    private final String EMAIL_DATA_FIRST = """
        Mickey Mouse, mckmouse@gmail.com
        Mickey Mouse, micky1@aws.com
        Minnie Mouse, minnie@verizon.net
        Robin Hood, rhood@gmail.com
        Linus Van Pelt, lvpelt2015@gmail.com
        Daffy Duck, daffy@google.com
        Mickey Mouse, micky1@aws.com
        """;

    private Set<Contact> expectedContactsFromEmail = new HashSet<>(
        List.of(
            Contact.withEmail(
                "Mickey",
                "",
                "Mouse",
                "mckmouse@gmail.com"
            ),
            Contact.withEmail(
                "Mickey",
                "",
                "Mouse",
                "micky1@aws.com"
            ),
            Contact.withEmail(
                "Minnie",
                "",
                "Mouse",
                "minnie@verizon.net"
            ),
            Contact.withEmail(
                "Robin",
                "",
                "Hood",
                "rhood@gmail.com"
            ),
            Contact.withEmail(
                "Linus",
                "",
                "Van Pelt",
                "lvpelt2015@gmail.com"
            ),
            Contact.withEmail(
                "Daffy",
                "",
                "Duck",
                "daffy@google.com"
            )
        )
    );
    private Set<Contact> expectedContactsFromPhone = new HashSet<>(
        List.of(
            Contact.withPhone(
                "Charlie",
                "",
                "Brown",
                "3334445555"
            ),
            Contact.withPhone(
                "Maid",
                "",
                "Marion",
                "9055465021"
            ),
            Contact.withPhone(
                "Mickey",
                "",
                "Mouse",
                "9998887777"
            ),
            Contact.withPhone(
                "Mickey",
                "",
                "Mouse",
                "9759998212"
            ),
            Contact.withPhone(
                "Minnie",
                "",
                "Mouse",
                "4567805666"
            ),
            Contact.withPhone(
                "Robin",
                "",
                "Hood",
                "5647893000"
            ),
            Contact.withPhone(
                "Robin",
                "",
                "Hood",
                "7899028222"
            ),
            Contact.withPhone(
                "Lucy",
                "",
                "Van Pelt",
                "9759998212"
            )
        )
    );

    @Nested
    @DisplayName("List of Contacts From Phone Data")
    class TestListOfContactsFromPhoneDaa {

        private List<Contact> resultantContactListFromPhoneData = new ArrayList<>();

        @Test
        public void testSetCreationWithPhoneNumbers() {
            Set<Contact> contactSetGeneratedByPhoneNumbers =
                createSetFromPhoneNumbers(PHONE_DATA_FIRST);

            assertEquals(8, contactSetGeneratedByPhoneNumbers.size());
            assertEquals(expectedContactsFromPhone, contactSetGeneratedByPhoneNumbers);
        }
    }

    @Nested
    @DisplayName("List of Contacts From Email Data")
    class TestListOfContactsFromEmailDaa {

        private List<Contact> resultantContactListFromEmailData = new ArrayList<>();

        @Test
        public void testSetCreationWithEmailAddresses() {
            Set<Contact> contactSetGeneratedByEmailAddresses =
                createSetFromEmailAddresses(EMAIL_DATA_FIRST);

            assertEquals(6, contactSetGeneratedByEmailAddresses.size());
            assertEquals(expectedContactsFromEmail, contactSetGeneratedByEmailAddresses);
        }
    }

    @Nested
    @DisplayName("Add a contact to a set of contacts")
    class TestAddContactToASetOfContacts {

        @Test
        public void addContactToASetOfContactWithPhoneNumbers() {
            Set<Contact> contactSetGeneratedByPhoneNumbers =
                createSetFromPhoneNumbers(PHONE_DATA_FIRST);

            assertEquals(8, contactSetGeneratedByPhoneNumbers.size());
            Contact newContact = Contact.withPhone(
                "Marvin",
                "Buster",
                "Smith",
                "5105181673"
            );

            contactSetGeneratedByPhoneNumbers.add(newContact);
            assertEquals(9, contactSetGeneratedByPhoneNumbers.size());
        }

        @Test
        public void addContactToASetOfContactEmailAddresses() {
            Set<Contact> contactSetGeneratedByEmailAddresses =
                createSetFromEmailAddresses(EMAIL_DATA_FIRST);

            assertEquals(6, contactSetGeneratedByEmailAddresses.size());
            Contact newContact = Contact.withEmail(
                "Marvin",
                "Buster",
                "Smith",
                "marvin_buster@example.com"
            );

            contactSetGeneratedByEmailAddresses.add(newContact);
            assertEquals(7, contactSetGeneratedByEmailAddresses.size());
        }
    }

    @Nested
    @DisplayName("Remove a contact from a set of contacts")
    class TestRemoveContactFromASetOfContacts {

        @Test
        public void removeContactToASetOfContactWithPhoneNumbers() {
            Set<Contact> contactSetGeneratedByPhoneNumbers =
                createSetFromPhoneNumbers(PHONE_DATA_FIRST);

            assertEquals(8, contactSetGeneratedByPhoneNumbers.size());
            Contact newContact = Contact.withPhone(
                "Minnie",
                "",
                "Mouse",
                "4567805666"
            );

            contactSetGeneratedByPhoneNumbers.remove(newContact);
            assertEquals(7, contactSetGeneratedByPhoneNumbers.size());
        }

        @Test
        public void removeContactToASetOfContactEmailAddresses() {
            Set<Contact> contactSetGeneratedByEmailAddresses =
                createSetFromEmailAddresses(EMAIL_DATA_FIRST);

            assertEquals(6, contactSetGeneratedByEmailAddresses.size());
            Contact newContact = Contact.withEmail(
                "Daffy",
                "",
                "Duck",
                "daffy@google.com"
            );

            contactSetGeneratedByEmailAddresses.remove(newContact);
            assertEquals(5, contactSetGeneratedByEmailAddresses.size());
        }
    }

    @Nested
    @DisplayName("test that a set contains a contact")
    class TestThatASetContainsAContact {

        @Test
        public void testSetContainsAPhoneContact() {
            Set<Contact> contactSetGeneratedByPhoneNumbers =
                createSetFromPhoneNumbers(PHONE_DATA_FIRST);

            Contact contact = Contact.withPhone(
                "Robin",
                "",
                "Hood",
                "5647893000"
            );

            assertTrue(contactSetGeneratedByPhoneNumbers.contains(contact));
        }

        @Test
        public void testSetContainsAnEmailContact() {
            Set<Contact> contactSetGeneratedByEmailAddress =
                createSetFromEmailAddresses(EMAIL_DATA_FIRST);

            Contact contact = Contact.withEmail(
                "Linus",
                "",
                "Van Pelt",
                "lvpelt2015@gmail.com"
            );

            assertTrue(contactSetGeneratedByEmailAddress.contains(contact));
        }
    }
}
