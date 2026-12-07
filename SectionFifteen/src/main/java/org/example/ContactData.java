package org.example;

import java.util.ArrayList;
import java.util.List;

public class ContactData {

    private static Contact lucy = new Contact(
        "Lucy",
        "",
        "Van Pelt",
        "lucy_vanpelt@example.com",
        "3294201792"
    );
    private static Contact robinHood = new Contact(
        "Robin",
        "",
        "Hood",
        "rhood@gmail.com",
        "3694418619"
    );
    private static Contact daffy = new Contact(
        "Daffy",
        "",
        "Duck",
        "daffy_duck@oracle.com",
        "3694418619"
    );

    private static Contact daisy = new Contact(
        "Daisy",
        "",
        "Duck",
        "daisy_duck@example.com",
        "5019262756"
    );

    private static List<Contact> fullListOfContacts = new ArrayList<>(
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

    private static List<Contact> fullListOfContactsWithoutDuplicates = new ArrayList<>(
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

    private static List<Contact> emails = new ArrayList<>(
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

    private static List<Contact> phones = new ArrayList<>(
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

    public static Contact getLucy() {
        return lucy;
    }

    public static Contact getRobinHood() {
        return robinHood;
    }

    public static Contact getDaffy() {
        return daffy;
    }

    public static Contact getDaisy() {
        return daisy;
    }

    public static List<Contact> getFullListOfContacts() {
        return fullListOfContacts;
    }

    public static List<Contact> getFullListOfContactsWithoutDuplicates() {
        return fullListOfContactsWithoutDuplicates;
    }

    public static List<Contact> getEmails() {
        return emails;
    }

    public static List<Contact> getPhones() {
        return phones;
    }
}
