package com.hashclick.taskmanager.controller;
import com.hashclick.taskmanager.model.Task;
import com.hashclick.taskmanager.service.TaskService;
import org.springframework.http.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service) { this.service = service; }

    @GetMapping public ResponseEntity<List<Task>> getAll() { return ResponseEntity.ok(service.getAll()); }
    @GetMapping("/{id}") public ResponseEntity<Task> getById(@PathVariable Long id) { return ResponseEntity.ok(service.getById(id)); }
    @PostMapping public ResponseEntity<Task> create(@RequestBody Task task, @AuthenticationPrincipal UserDetails u) { return ResponseEntity.status(HttpStatus.CREATED).body(service.create(task, u.getUsername())); }
    @PutMapping("/{id}") public ResponseEntity<Task> update(@PathVariable Long id, @RequestBody Task task) { return ResponseEntity.ok(service.update(id, task)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
