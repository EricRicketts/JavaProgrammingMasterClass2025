package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContactListTest {

    private final String PHONE_DATA_FIRST = """
        Charlie Brown, 3334445555
        Maid Marion, 1234567890
        Mickey Mouse, 9998887777
        Mickey Mouse, 1247489758
        Minnie Mouse, 4567805666
        Robin Hood, 5647893000
        Robin Hood, 7899028222
        Lucy Van Pelt, 5642086852
        Mickey Mouse, 9998887777
        """;

    private final String EMAIL_DATA_FIRST = """
        Mickey Mouse, mckmouse@gmail.com
        Mickey Mouse, micky1@aws.com
        Minnie Mouse, minnie@verizon.net
        Robin Hood, rhood@gmail.com
        Linus Van Pelt, lvpelt2015@gmail.com
        Daffy Duck, daffy@google.com
        """;


    @Nested
    @DisplayName("List of Contacts From Phone Data")
    class TestListOfContactsFromPhoneDaa {

        private List<Contact> resultantContactListFromPhoneData = new ArrayList<>();

        @Test
        public void testSetCreationWithPhoneNumbers() {
            Set<Contact> contactSetGeneratedByPhoneNumbers = new HashSet<>();
            String[] contactsAndPhoneNumbers = PHONE_DATA_FIRST.split("\\n");
            for (String contactAndPhoneNumber : contactsAndPhoneNumbers) {
                String[] dataForContactAndPhoneNumber = contactAndPhoneNumber.split(",");
                String contactName = dataForContactAndPhoneNumber[0].trim();
                String contactPhoneNumber = dataForContactAndPhoneNumber[1].trim();

                String[] firstAndLastNames = contactName.split("\\s+");
                String firstName = firstAndLastNames[0];
                String lastName = firstAndLastNames[1];

                int x = 1;
            }
        }
    }
}
