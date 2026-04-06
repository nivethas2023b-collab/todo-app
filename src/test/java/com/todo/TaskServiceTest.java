package com.todo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    TaskService service = new TaskService();

    @Test
    void testAddTask() {
        Task task = service.addTask("Study", "Java");

        assertEquals("Study", task.getTitle());
        assertFalse(task.isCompleted());
    }

    @Test
    void testUpdateTask() {
        Task task = service.addTask("Old", "Old Desc");

        Task updated = service.updateTask(task.getId(), "New", "New Desc", true);

        assertEquals("New", updated.getTitle());
        assertTrue(updated.isCompleted());
    }

    @Test
    void testDeleteTask() {
        Task task = service.addTask("Temp", "Delete");

        service.deleteTask(task.getId());

        assertThrows(RuntimeException.class, () -> {
            service.deleteTask(task.getId());
        });
    }
}