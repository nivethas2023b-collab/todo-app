package com.todo;

import java.util.*;

public class TaskService {

    private Map<Integer, Task> tasks = new HashMap<>();
    private int idCounter = 1;

    public Task addTask(String title, String description) {
        Task task = new Task(idCounter++, title, description);
        tasks.put(task.getId(), task);
        return task;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Task updateTask(int id, String title, String description, boolean completed) {
        Task task = tasks.get(id);
        if (task == null) throw new RuntimeException("Task not found");

        task.setTitle(title);
        task.setDescription(description);
        task.setCompleted(completed);
        return task;
    }

    public void deleteTask(int id) {
        if (!tasks.containsKey(id)) {
            throw new RuntimeException("Task not found");
        }
        tasks.remove(id);
    }
}