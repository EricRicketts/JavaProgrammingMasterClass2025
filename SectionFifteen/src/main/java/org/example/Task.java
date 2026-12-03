package org.example;

import java.util.Objects;

public class Task implements Comparable<Task> {

    private String assignee, projectName, projectDescription;
    private Status status;
    private Priority priority;

    public Task(
        String assignee,
        String projectName,
        String projectDescription,
        Priority priority,
        Status status
    ) {
        this.assignee = assignee;
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.priority = priority;
        this.status = status;
    }

    public Task(
        String assignee,
        String projectName,
        String projectDescription,
        Priority priority
    ) {
        this(
            assignee,
            projectName,
            projectDescription,
            priority,
            assignee == null ? Status.IN_QUEUE : Status.ASSIGNED);
    }

    public Task(
        String projectName,
        String projectDescription,
        Priority priority
    ) {
        this(
            null,
            projectName,
            projectDescription,
            priority);
    }

    // Getters
    public String getAssignee() {
        return this.assignee;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public String getProjectDescription() {
        return this.projectDescription;
    }

    public Status getStatus() {
        return this.status;
    }

    public Priority getPriority() {
        return this.priority;
    }

    // Setters
    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "%-20s %-25s %-10s %-10s %s".formatted(
            projectName,
            projectDescription,
            priority,
            assignee,
            status
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return
            Objects.equals(getProjectName().toLowerCase(), task.getProjectName().toLowerCase()) &&
                Objects.equals(getProjectDescription().toLowerCase(), task.getProjectDescription().toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getProjectName(), getProjectDescription());
    }

    @Override
    public int compareTo(Task other) {
        int firstCompare =
            this.getProjectName().compareToIgnoreCase(other.getProjectName());
        int secondCompare =
            this.getProjectDescription().compareToIgnoreCase(other.getProjectDescription());

        if (firstCompare == 0) {
            return secondCompare;
        } else {
            return firstCompare;
        }
    }
}
