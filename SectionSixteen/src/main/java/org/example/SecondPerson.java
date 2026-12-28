package org.example;

import java.util.Arrays;
import java.util.Objects;

public record SecondPerson(String name, String dateOfBirth, SecondPerson[] kids) {

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SecondPerson that = (SecondPerson) o;
        return Objects.equals(name(), that.name()) &&
            Objects.equals(dateOfBirth(), that.dateOfBirth()) &&
            Objects.deepEquals(kids(), that.kids());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name(), dateOfBirth(), Arrays.hashCode(kids()));
    }

    @Override
    public String toString() {
        return "SecondPerson{" +
            "name='" + name + '\'' +
            ", kids=" + Arrays.toString(kids) +
            '}';
    }
}
