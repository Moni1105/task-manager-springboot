package com.sample.taskmanger.controller;



import com.sample.taskmanger.model.TaskPriority;
import com.sample.taskmanger.model.TaskStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.sample.taskmanger.dto.CreateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskStatusRequest;
import com.sample.taskmanger.model.Task;
import com.sample.taskmanger.service.TaskService;
import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }
    @PostMapping()
    public ResponseEntity<Task> createTask(@Valid @RequestBody CreateTaskRequest request){
        Task CreatedTask=taskService.createTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(CreatedTask);

    }

    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks(@RequestParam(required = false) TaskStatus status, @RequestParam(required = false) TaskPriority priority){

        return ResponseEntity.ok(taskService.getAllTasks(status,priority));
    }

    @GetMapping("/{id}")
    public  ResponseEntity<Task> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getTaskById(id));


    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,@Valid @RequestBody UpdateTaskRequest request){
        return ResponseEntity.ok( taskService.updateTask(id,request));
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
       return ResponseEntity.noContent().build();
        //return "Task deleted successfully";

    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(@PathVariable  Long id, @Valid @RequestBody UpdateTaskStatusRequest request){
        return ResponseEntity.ok(taskService.updateTaskStatus(id,request));
    }

}
