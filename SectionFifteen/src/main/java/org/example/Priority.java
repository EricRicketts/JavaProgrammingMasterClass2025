package org.example;

public enum Priority {

    HIGH, MEDIUM, LOW;

    @Override
    public String toString() {
        int endIndex = this.name().length();
        Character firstLetter = this.name().charAt(0);
        String lowerCaseStringAfterFirstCharacter =
            this.name().substring(1, endIndex).toLowerCase();

        return firstLetter + lowerCaseStringAfterFirstCharacter;

    }
}
