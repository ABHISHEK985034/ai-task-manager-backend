package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import com.example.taskmanager.ai.TaskPriorityAI;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskPriorityAI taskPriorityAI;

    // CREATE TASK
    @PostMapping
    public Task createTask(@RequestBody Task task) {

        if (task.getCompleted() == null) {
            task.setCompleted(false);
        }

        String priority =
                taskPriorityAI.predictPriority(
                        task.getTitle(),
                        task.getDescription()
                );

        task.setPriority(priority);

        return taskRepository.save(task);
    }

    // GET ALL TASKS
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // UPDATE TASK
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        Task existing = taskRepository.findById(id).orElseThrow();

        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setCompleted(task.getCompleted());

        return taskRepository.save(existing);
    }

    // DELETE TASK
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}


