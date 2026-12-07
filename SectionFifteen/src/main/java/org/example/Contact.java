package org.example;

import java.util.Objects;
import java.util.Comparator;

public class Contact implements Comparable<Contact> {

    private String firstName, middleName, lastName;
    String email, phoneNumber;

    public Contact(String firstName, String middleName, String lastName, String email, String phoneNumber) {
        this.firstName = verifyName(firstName);
        this.setMiddleName(middleName);
        this.lastName = verifyName(lastName);
        this.email = verifyEmail(email);
        String verifiedPhoneNumber = verifyPhoneNumber(phoneNumber);
        this.phoneNumber = transformPhoneNumber(verifiedPhoneNumber);
    }

    public Contact(String firstName, String middleName, String lastName) {
        this(
            firstName,
            middleName,
            lastName,
            firstName.toLowerCase()
                .concat("_")
                .concat(lastName.toLowerCase()
                .concat("@example.org")),
            "2125550123");
    }

    public Contact() {
        this(
            "John",
            "Wright",
            "Doe",
            "john_doe@example.com",
            "2125550123");
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        if (middleName.isBlank()) {
            return  firstName.concat(" ").concat(lastName);
        } else {
            return firstName.concat(" ").concat(middleName).concat(" ").concat(lastName);
        }
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String newPhoneNumber) {
        String verifiedPhoneNumber = verifyPhoneNumber(newPhoneNumber);
        this.phoneNumber = transformPhoneNumber(verifiedPhoneNumber);
    }

    public void setEmail(String newEmail) {
        this.email = verifyEmail(newEmail);
    }

    public void setFirstName(String newFirstName) {
        this.firstName = verifyName(newFirstName);
    }

    public void setMiddleName(String newMiddleName) {
        this.middleName = newMiddleName.isBlank()? "" : verifyName(newMiddleName);
    }

    public void setLastName(String newLastName) {
        this.lastName = verifyName(newLastName);
    }

    public void setFullName(String newFullName) {
        String[] partsOfName = newFullName.split("\\s+");
        if (partsOfName.length == 3) {
            this.setFirstName(partsOfName[0]);
            this.setMiddleName(partsOfName[1]);
            this.setLastName(partsOfName[2]);
        } else {
            this.setFirstName(partsOfName[0]);
            this.setMiddleName("");
            this.setLastName(partsOfName[1]);
        }
    }

    public Contact mergeContactData(Contact contact) {
        Contact mergedContact = new Contact();
        // Essential Data for Current Contact
        String currentPhoneNumber = this.getPhoneNumber();
        String currentEmail = this.getEmail();
        String currentFullName = this.getFullName();

        // Essential Datta for Incoming Contact
        String contactPhoneNumber = contact.getPhoneNumber();
        String contactEmail = contact.getEmail();
        String contactFullName = contact.getFullName();

        if (!currentFullName.equals(contactFullName)) {
            this.setFullName(contactFullName);
            mergedContact.setFullName(contactFullName);
        }
        if (!currentEmail.equals(contactEmail)) {
            this.setEmail(contactEmail);
            mergedContact.setEmail(contactEmail);
        }
        if (!currentPhoneNumber.equals(contactPhoneNumber)){
            String unFormattedPhoneNumber = this.unTransFormPhoneNumber(contactPhoneNumber);
            this.setPhoneNumber(unFormattedPhoneNumber);
            mergedContact.setPhoneNumber(unFormattedPhoneNumber);
        }

        return mergedContact;
    }

    public static Contact withEmail(
        String firstName,
        String middleName,
        String lastName,
        String email) {

        return new Contact(firstName, middleName, lastName, email, "2125550123");
    }
    public static Contact withPhone(
        String firstName,
        String middleName,
        String lastName,
        String phoneNumber) {

        String email = (firstName + "_" + lastName)
            .toLowerCase(java.util.Locale.ROOT)
            .replaceAll("\\s+", "_") + "@example.org";

        return new Contact(firstName, middleName, lastName, email, phoneNumber);
    }

    @Override
    public boolean equals(Object object) {
        if (Objects.isNull(object)) return false;
        if (object.getClass() != this.getClass()) return false;
        if (this == object) return true;

        Contact contact = (Contact) object;
        return this.getFirstName().equals(contact.getFirstName()) &&
            this.getMiddleName().equals(contact.getMiddleName()) &&
            this.getLastName().equals(contact.getLastName()) &&
            Objects.equals(this.getEmail(), contact.getEmail()) &&
            Objects.equals(this.getPhoneNumber(), contact.getPhoneNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.getFirstName(),
            this.getMiddleName(),
            this.getLastName(),
            this.getEmail(),
            this.getPhoneNumber()
        );
    }

    @Override
    public String toString() {
        return "Contact Name: "
            .concat(this.getFullName())
            .concat("; Email: ")
            .concat(this.getEmail())
            .concat("; Phone Number: ")
            .concat(this.getPhoneNumber())
            .concat("\n");
    }

    private String verifyEmail(String email) {
        // Replace any spaces in the email with underscores.
        if (email.isBlank()) return "";
        boolean isValidEmail = NameEmailAndPhoneValidator.isValidEmail(email);
        if (!isValidEmail) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return email;
    }

    private String verifyName(String name) {
        boolean isValidName = NameEmailAndPhoneValidator.isValidUnicodeName(name);
        if (!isValidName) {
            throw new IllegalArgumentException("Invalid name format");
        }
        return name;
    }

    private String verifyPhoneNumber(String phoneNumber) {
        if (!isAllDigits(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be all digits");
        }
        boolean isValidPhoneNumber =
            NameEmailAndPhoneValidator
                .isValidUSPhoneNumber(phoneNumber);
        if (!isValidPhoneNumber) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
        return phoneNumber;
    }

    private String transformPhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber.replaceAll("\\s+", "");
        String areaCode = "(".concat(phoneNumber.substring(0, 3)).concat(") ");
        String exchangeCode = phoneNumber.substring(3, 6).concat("-");
        String lineNumber = phoneNumber.substring(6);

        return areaCode.concat(exchangeCode).concat(lineNumber);
    }

    private boolean isAllDigits(String phoneNumber) {
        return Objects.nonNull(phoneNumber) &&
            !phoneNumber.isEmpty() &&
            phoneNumber.chars().allMatch(Character::isDigit);
    }

    private String unTransFormPhoneNumber(String phoneNumber) {
        phoneNumber = phoneNumber
            .replaceAll("[()]", "")
            .replaceAll("\\s+", "")
            .replaceAll("-", "")
            .replaceAll("L", "");

        return phoneNumber;
    }

    @Override
    public int compareTo(Contact other) {
        return Comparator.comparing(Contact::getFirstName)
            .thenComparing(Contact::getMiddleName)
            .thenComparing(Contact::getLastName)
            .thenComparing(Contact::getEmail)
            .thenComparing(Contact::getPhoneNumber)
            .compare(this, other);
    }
}
