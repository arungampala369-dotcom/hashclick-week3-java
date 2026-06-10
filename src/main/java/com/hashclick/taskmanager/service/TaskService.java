package com.hashclick.taskmanager.service;
import com.hashclick.taskmanager.model.*;
import com.hashclick.taskmanager.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo=taskRepo; this.userRepo=userRepo;
    }

    public List<Task> getAll() { return taskRepo.findAll(); }

    public Task getById(Long id) { return taskRepo.findById(id).orElseThrow(() -> new RuntimeException("Task not found: " + id)); }

    public Task create(Task task, String email) {
        User u = userRepo.findByEmail(email).orElseThrow();
        task.setCreatedBy(u);
        return taskRepo.save(task);
    }

    public Task update(Long id, Task updated) {
        Task t = getById(id);
        t.setTitle(updated.getTitle());
        t.setDescription(updated.getDescription());
        t.setStatus(updated.getStatus());
        t.setPriority(updated.getPriority());
        t.setDueDate(updated.getDueDate());
        return taskRepo.save(t);
    }

    public void delete(Long id) { taskRepo.deleteById(id); }
}
