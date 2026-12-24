package org.example;

import java.util.Arrays;

public record PersonRecord(String name, String dateOfBirth, PersonRecord[] kids) {

    public PersonRecord(String name, String dateOfBirth) {
        this(name, dateOfBirth, new PersonRecord[20]);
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
