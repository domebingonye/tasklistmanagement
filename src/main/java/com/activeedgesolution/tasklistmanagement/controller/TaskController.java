package com.activeedgesolution.tasklistmanagement.controller;

import com.activeedgesolution.tasklistmanagement.dto.Task;
import com.activeedgesolution.tasklistmanagement.dto.TaskSearchRequest;
import com.activeedgesolution.tasklistmanagement.dto.response.BaseResponse;
import com.activeedgesolution.tasklistmanagement.service.TaskDaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequiredArgsConstructor
@RequestMapping("/api/vi/task")
public class TaskController {
    private final TaskDaoService taskDaoService;

    @PostMapping
    public ResponseEntity<Task> createTask(Task task){
        return ResponseEntity.ok().body(taskDaoService.create(task));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok().body(taskDaoService.getTaskById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Task>> searchTask(TaskSearchRequest request){
        return ResponseEntity.ok().body(taskDaoService.search(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTaskById(@PathVariable Long id, @RequestBody Task task){
        return ResponseEntity.ok().body(taskDaoService.update(id, task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse> deleteTaskById(@PathVariable Long id){
        return ResponseEntity.ok().body(taskDaoService.delete(id));
    }
}
