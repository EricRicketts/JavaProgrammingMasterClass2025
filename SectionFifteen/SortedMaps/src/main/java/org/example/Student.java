package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Student {

    public static int lastId = 1;
    private String name;
    private int id;
    private List<Course> courseList;

    public Student(String name, List<Course> courses) {
        this.name = name;
        this.id = lastId++;
        this.courseList = courses;
    }

    public Student(String name, Course course) {
        this(name, new ArrayList<>(List.of(course)));
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void addCourse(Course course) {
        courseList.add(course);
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courseList);
    }

    @Override
    public String toString() {
        String[] courseNames = new String[courseList.size()];
        Arrays.setAll(courseNames, i -> courseList.get(i).name());

        return "[%d] : %s".formatted(id, String.join(", ", courseNames));
    }
}
