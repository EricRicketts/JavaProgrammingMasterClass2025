package org.example;

import java.util.List;

public class Student {

    public static int lastId = 1;
    private String name;
    private int id;
    private List<Course> courses;

    public Student(String name) {
        this.name = name;
        this.id = lastId++;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
