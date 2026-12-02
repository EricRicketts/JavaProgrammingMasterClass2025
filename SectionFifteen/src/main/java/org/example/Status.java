package org.example;

public enum Status {

     IN_QUEUE, ASSIGNED, IN_PROGRESS;

    public String toString() {
        return this.name().toLowerCase().replaceAll("_", " ");
    }
}
