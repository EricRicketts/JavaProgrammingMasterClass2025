package org.example;

public class Task implements Comparable<Task> {

    private String assignee, projectName, projectDescription, status, priority;

    public Task(
        String assignee,
        String projectName,
        String projectDescription,
        Status statusValue,
        Priority priorityValue
    ) {
        this.assignee = assignee;
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.status = statusValue.toString();
        this.priority = priorityValue.toString();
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

    public String getStatus() {
        return this.status;
    }

    public String getPriority() {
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
        this.status = status.toString();
    }

    public void setPriority(Priority priority) {
        this.priority = priority.toString();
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
