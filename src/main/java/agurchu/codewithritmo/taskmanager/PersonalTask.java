package agurchu.codewithritmo.taskmanager;

import java.util.Objects;

public class PersonalTask extends Task {

    private String taskName;
    private String dueDate;
    private int estimatedTime;
    private final String priority = "Low";

    public PersonalTask() {
        taskName = "Personal Task";
        dueDate = "2025-01-01";
        estimatedTime = 30;
    }

    public PersonalTask(String taskName, String dueDate, int estimatedTime) {
        this.taskName = taskName;
        this.dueDate = dueDate;
        this.estimatedTime = estimatedTime;
    }

    @Override
    public String getTaskName() {

        return taskName;
    }

    @Override
    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public String getDueDate() {

        return dueDate;
    }

    @Override
    public void setDueDate(String dueDate) {
        this.dueDate=dueDate;
    }

    @Override
    public int getEstimatedTime() {

        return estimatedTime;
    }

    @Override
    public void setEstimatedTime(int estimatedTime) {
        this.estimatedTime = Math.max(estimatedTime, 0);
    }

    @Override
    public String getPriority() {

        return priority;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PersonalTask that)) return false;
        return estimatedTime == that.estimatedTime && Objects.equals(taskName, that.taskName) && Objects.equals(dueDate, that.dueDate) && Objects.equals(priority, that.priority);
    }

    @Override
    public int hashCode() {
        return Objects.hash(taskName, dueDate, estimatedTime, priority);
    }
}
