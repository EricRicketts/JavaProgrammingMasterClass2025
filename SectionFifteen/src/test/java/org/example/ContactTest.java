package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContactTest {

    private Contact contact, secondContact;

    @BeforeEach
    public void setUp() {
        contact = new Contact(
            "Eric",
            "Vernon",
            "Ricketts",
            "eric_ricketts@icloud.com",
            "9194495529"
        );
    }

    @Nested
    @DisplayName("test getters for all names")
    class TestGettersForAllNames {

        @Test
        public void testFirstNameGetter() {
            assertEquals("Eric", contact.getFirstName());
        }

        @Test
        public void testLastNameGetter() {
            assertEquals("Ricketts", contact.getLastName());
        }

        @Test
        public void testMiddleNameGetter() {
            assertEquals("Vernon", contact.getMiddleName());
        }

        @Test
        public void testFullNameGetter() {
            assertEquals("Eric Vernon Ricketts", contact.getFullName());
        }

        @Test
        public void testFullNameGetterFirstAndLastNameOnly() {
            contact = new Contact("Louis", "", "Armstrong");
            assertEquals("Louis Armstrong", contact.getFullName());
        }
    }

    @Nested
    @DisplayName("test email and phone number getters")
    class TestEmailAndPhoneNumberGetters {

        @Test
        public void testEmailGetter() {
            String emails = "";
            if (!contact.getEmail().isEmpty()) {
                emails = contact.getEmail();
            }
            assertEquals("eric_ricketts@icloud.com", emails);
        }

        @Test
        public void testPhoneGetter() {
            String phones = "";
            if (!contact.getPhoneNumber().isEmpty()) {
                phones = contact.getPhoneNumber();
            }
            assertEquals("(919) 449-5529", phones);

        }
    }

    @Nested
    @DisplayName("test verification methods")
    class TestVerificationMethods {

        @Test
        public void testVerifyNameMethodBlankFirstName() {
            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () -> new Contact(
                    "", "Vernon", "Ricketts",
                    "eric_ricketts@icloud.com", "9194495529"
                ));

            assertEquals("Invalid name format", exception.getMessage());
        }

        @Test
        public void testVerifyNameMethodNullMiddleName() {
            Exception exception = assertThrowsExactly(
                NullPointerException.class, () -> new Contact(
                    "Eric", null, "Ricketts",
                    "eric_ricketts@icloud.com", "9194495529"
                ));

            assertEquals("Cannot invoke \"String.isBlank()\" because \"newMiddleName\" is null", exception.getMessage());
        }

        @Test
        public void testVerifyNameMethodIncorrectLastName() {
            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () -> new Contact(
                    "Eric", "Vernon", "E@#Name",
                    "eric_ricketts@icloud.com", "9194495529"
                ));

            assertEquals("Invalid name format", exception.getMessage());
        }

        @Test
        public void testVerifyNameDoesNotAllowNumeralsInName() {
            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () -> new Contact(
                    "Eric", "Vernon", "E1Name",
                    "eric_ricketts@icloud.com", "9194495529"
                ));

            assertEquals("Invalid name format", exception.getMessage());
        }

        @Test
        public void testVerifyEmailDoesNotAllowIncorrectlyFormattedEmail() {
            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () -> new Contact(
                    "Eric", "Vernon", "Ricketts",
                    "eric ricketts@icloud.com", "9194495529"
                ));

            assertEquals("Invalid email format", exception.getMessage());
        }

        @Test
        public void testVerifyPhoneNumberDoesNotAllowIncorrectlyFormattedPhoneNumber() {
            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () -> new Contact(
                    "Eric", "Vernon", "Ricketts",
                    "eric_ricketts@icloud.com", "919495529"
                ));

            assertEquals("Invalid phone number format", exception.getMessage());
        }

        @Test
        public void testVerifyContactFirstPhoneSetter() {
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
            contact.setPhoneNumber("9194495456");

            assertEquals("(919) 449-5456", contact.getPhoneNumber());
        }

        @Test
        public void verifyPhoneSettersDoNotAllowInvalidPhoneNumbers() {
            assertEquals("(919) 449-5529", contact.getPhoneNumber());

            Exception exception = assertThrowsExactly(
                IllegalArgumentException.class, () ->
                contact.setPhoneNumber("50433112345")
            );

            assertEquals("Invalid phone number format", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("test equals method")
    class TestContactEqualsMethod {

        @Test
        public void TestTwoEqualContact() {
            secondContact = new Contact(
                "Eric",
                "Vernon",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9194495529"
            );

            assertEquals(contact, secondContact);
        }

        @Test
        public void testContactsDifferByName() {
            secondContact = new Contact(
                "James",
                "Bruce",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9194495529"
            );

            assertNotEquals(contact, secondContact);
        }

        @Test
        public void testContactsDifferByEmail() {
            secondContact = new Contact(
                "Eric",
                "Vernon",
                "Ricketts",
                "eric_ricketts@example.org",
                "9194495529"
            );

            assertNotEquals(contact, secondContact);
        }

        @Test
        public void testContactsDifferByPhoneNumber() {
            secondContact = new Contact(
                "Eric",
                "Vernon",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9194495429"
            );

            assertNotEquals(contact, secondContact);
        }
    }

    @Nested
    @DisplayName("test different constructors")
    class TestDifferentContactConstructors {

        @Test
        public void testFourArgumentConstructorNameAndPhoneNumber() {
            contact = Contact.withPhone(
                "Eric",
                "Vernon",
                "Ricketts",
                "9194495529");

            assertEquals("Eric Vernon Ricketts", contact.getFullName());
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
            assertEquals("eric_ricketts@example.org", contact.getEmail());
        }

        @Test
        public void testFourArgumentConstructorNameAndEmail() {
            contact = Contact.withEmail(
                "Eric",
                "Vernon",
                "Ricketts",
                "eric_ricketts@icloud.com"
            );

            assertEquals("Eric Vernon Ricketts", contact.getFullName());
            assertEquals("(212) 555-0123", contact.getPhoneNumber());
            assertEquals("eric_ricketts@icloud.com", contact.getEmail());
        }

        @Test
        public void testThreeArgumentConstructorForNameOnly() {
            contact = new Contact("James", "Bruce", "Ricketts");

            assertEquals("James Bruce Ricketts", contact.getFullName());
            assertEquals("(212) 555-0123", contact.getPhoneNumber());
            assertEquals("james_ricketts@example.org", contact.getEmail());
        }

        @Test
        public void testNoArgumentConstructor() {
            contact = new Contact();

            assertEquals("John Wright Doe", contact.getFullName());
            assertEquals("(212) 555-0123", contact.getPhoneNumber());
            assertEquals("john_doe@example.com", contact.getEmail());
        }
    }

    @Nested
    @DisplayName("test to string")
    class TestToString {

        @Test
        public void testToString() {
            String expected =
                "Contact Name: Eric Vernon Ricketts; Email: eric_ricketts@icloud.com; Phone Number: (919) 449-5529\n";

            assertEquals(expected, contact.toString());
        }
    }

    @Nested
    @DisplayName("test merged contact")
    class TestMergedContact {

        @Test
        public void testMergeContactsWithDifferentFirstNames() {
            Contact expectedContact = new Contact(
                "James",
                "Vernon",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9194495529"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("James", contact.getFirstName());
            assertEquals("Vernon", contact.getMiddleName());
            assertEquals("Ricketts", contact.getLastName());
            assertEquals("eric_ricketts@icloud.com", contact.getEmail());
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
        }

        @Test
        public void testMergeContactsWithDifferentMiddleNames() {
            Contact expectedContact = new Contact(
                "Eric",
                "Wright",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9194495529"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("Eric", contact.getFirstName());
            assertEquals("Wright", contact.getMiddleName());
            assertEquals("Ricketts", contact.getLastName());
            assertEquals("eric_ricketts@icloud.com", contact.getEmail());
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
        }

        @Test
        public void testMergeContactsWithDifferentLastNames() {
            Contact expectedContact = new Contact(
                "Eric",
                "Vernon",
                "Rosebud",
                "eric_ricketts@icloud.com",
                "9194495529"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("Eric", contact.getFirstName());
            assertEquals("Vernon", contact.getMiddleName());
            assertEquals("Rosebud", contact.getLastName());
            assertEquals("eric_ricketts@icloud.com", contact.getEmail());
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
        }

        @Test
        public void testMergeContactsWithDifferentEmails() {
            Contact expectedContact = new Contact(
                "Eric",
                "Vernon",
                "Ricketts",
                "foo_bar@example.com",
                "9194495529"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("Eric", contact.getFirstName());
            assertEquals("Vernon", contact.getMiddleName());
            assertEquals("Ricketts", contact.getLastName());
            assertEquals("foo_bar@example.com", contact.getEmail());
            assertEquals("(919) 449-5529", contact.getPhoneNumber());
        }

        @Test
        public void testMergeContactsWithDifferentPhoneNumbers() {
            Contact expectedContact = new Contact(
                "Eric",
                "Vernon",
                "Ricketts",
                "eric_ricketts@icloud.com",
                "9055465021"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("Eric", contact.getFirstName());
            assertEquals("Vernon", contact.getMiddleName());
            assertEquals("Ricketts", contact.getLastName());
            assertEquals("eric_ricketts@icloud.com", contact.getEmail());
            assertEquals("(905) 546-5021", contact.getPhoneNumber());
        }

        @Test
        public void testMergeContactsWithCompletelyDifferentData() {
            Contact expectedContact = new Contact(
                "John",
                "Nobody",
                "Doe",
                "john_doe@example.com",
                "9197465544"
            );

            contact.mergeContactData(expectedContact);

            assertEquals("John", contact.getFirstName());
            assertEquals("Nobody", contact.getMiddleName());
            assertEquals("Doe", contact.getLastName());
            assertEquals("john_doe@example.com", contact.getEmail());
            assertEquals("(919) 746-5544", contact.getPhoneNumber());
        }
    }
}
