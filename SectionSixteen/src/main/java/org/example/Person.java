package org.example;

import java.util.Arrays;

public class Person {

    private String name, dateOfBirth;
    private Person[] kids;

    public Person(String name, String dateOfBirth, Person[] kids) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.kids = kids;
    }

    public Person(String name, String dateOfBirth) {
        this(name, dateOfBirth, null);
    }

    public Person() {

    }

    public String getName() {
        return name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public Person[] getKids() {
        return kids;
    }

    public void setKids(Person[] kids) {
        this.kids = kids;
    }

    @Override
    public String toString() {
        String kidString = "N/A";
        if (kids != null) {
            String[] names = new String[kids.length];
            Arrays.setAll(names, i -> names[i] = kids[i] == null ? "" : kids[i].name);
            kidString = String.join(", ", names);
        }
        return name + ", Date of Birth = " + dateOfBirth + ", kids = " + kidString;
    }
}
