package com.test.test.controller;

import com.test.test.dto.RequestTaskDto;
import com.test.test.dto.TaskDto;
import com.test.test.enums.TaskStatus;
import com.test.test.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    final private TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskDto> createTask(@Valid @RequestBody RequestTaskDto request){
        TaskDto taskDto = taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskDto);
    }
    @GetMapping
    public ResponseEntity<List<TaskDto>> getTasksByStatus(@RequestParam(required = false) TaskStatus status){
        List<TaskDto> response = taskService.findByStatus(status);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable Long id){
        TaskDto response = taskService.findTaskById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody RequestTaskDto request){

        TaskDto response = taskService.updateTask(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TaskDto> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus status
    ){
        TaskDto response = taskService.updateTaskStatus(id, status);
        return ResponseEntity.ok(response);
    }



}
