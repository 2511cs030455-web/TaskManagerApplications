package com.example.task_manager;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/tasks")
public class Taskcontroller {
    private List<Task> tasks = new ArrayList<>(Arrays.asList(
        new Task(1L, "Learn Spring", "Watch tutorials", false),
        new Task(2L, "Build a Project", "Create a Task Manager App", false),
        new Task(3L, "Deploy to Cloud", "Put it on the Internet", true)
    ));

    
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }
    @PostMapping("path")
    public Task createTask(@RequestBody Task newTask) {
        System.out.println("Creating task: " + newTask.getTitle());
        newTask.setId(nextId++);
        tasks.add(newTask);
        return newTask;
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            if (task.getId().equals(id)) {
                updatedTask.setId(id);
                tasks.set(i, updatedTask);
                return updatedTask;
            }
        }
        return null;
    }
}