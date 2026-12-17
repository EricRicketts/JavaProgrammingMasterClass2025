package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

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
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return getId() == student.getId() &&
            Objects.equals(getName(), student.getName()) &&
            Objects.equals(courseList, student.courseList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getId(), courseList);
    }

    public void removeCourse(Course courseToRemove) {
        for (Course currentCourse : courseList) {
            if (Objects.equals(courseToRemove, currentCourse)) {
                courseList.remove(courseToRemove);
                break;
            }
        }
    }

    @Override
    public String toString() {
        String[] courseNames = new String[courseList.size()];
        Arrays.setAll(courseNames, i -> courseList.get(i).name());

        return "[%d] : %s".formatted(id, String.join(", ", courseNames));
    }
}
