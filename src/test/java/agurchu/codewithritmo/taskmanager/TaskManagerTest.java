package agurchu.codewithritmo.taskmanager;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

public class TaskManagerTest {
    @Test
    public void testAddingTask() {
        TaskManager manager = new TaskManager();
        manager.addTask("New Task", "2025-02-01", 45, "personal");
        assertEquals(4, manager.getListOfTasks().size());
    }

    @Test
    public void testRemoveTask() {
        TaskManager manager = new TaskManager();
        final List<Task> tasks = manager.getListOfTasks();
        final int taskCountAtStart = tasks.size();

        final Optional<Task> taskToRemove = tasks.stream()
                .filter(task -> task instanceof PersonalTask)
                .findFirst();
        taskToRemove.ifPresentOrElse(
                task -> manager.removeTask(task.getTaskName()),
                Assertions::fail);

        assertEquals(taskCountAtStart - 1, manager.getListOfTasks().size());

    }
}
