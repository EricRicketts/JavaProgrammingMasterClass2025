package org.example;

public enum Status {

     ASSIGNED, IN_PROGRESS, NOT_YET_ASSIGNED;

    public String toString() {
        return this.name().toLowerCase().replaceAll("_", " ");
    }
}
