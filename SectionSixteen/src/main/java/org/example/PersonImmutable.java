package org.example;

import java.util.Arrays;
import java.util.Objects;

public class PersonImmutable {

    private final String name, dateOfBirth;
    private final PersonImmutable[] kids;

    /*
        The code below is important to understand for the sake of better understanding
        designing an immutable class.  With the class as defined, external code cannot
        modify the internal kids array.  The constructor copies the supplied array and
        the getKids() method returns a copy of the internal kids array.  The array itself
        remains mutable, so code added inside the PersonImmutable class could still change
        any element within the array.  However, with regard to defensive programming, the
        code ensures external code cannot modify the contents of the kids field.  So even
        if the kids array itself is modified else where in the larger code base then the
        internal state of the kids array remains unchanged.

        One other concept to keep in mind is that if a field is declared final in Java,
        then after initialization, the field declared final cannot be assigned a new value.
    */
    public PersonImmutable(String name, String dateOfBirth, PersonImmutable[] kids) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.kids = checkKids(kids);
    }

    public PersonImmutable(String name, String dateOfBirth) {
        this(name, dateOfBirth, null);
    }

    public PersonImmutable() {
        this(null, null, null);
    }

    public String getName() {
        return name;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public PersonImmutable[] getKids() {
       return checkKids(kids);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PersonImmutable that = (PersonImmutable) o;
        return Objects.equals(getName(), that.getName()) &&
            Objects.equals(getDateOfBirth(), that.getDateOfBirth()) &&
            Objects.deepEquals(getKids(), that.getKids());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getDateOfBirth(), Arrays.hashCode(getKids()));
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

    private PersonImmutable[] checkKids(PersonImmutable[] kids) {
        return Objects.isNull(kids) ? null : Arrays.copyOf(kids, kids.length);
    }
}
