package com.sample.taskmanger.controller;



import org.springframework.web.bind.annotation.*;
import com.sample.taskmanger.dto.CreateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskRequest;
import com.sample.taskmanger.model.Task;
import com.sample.taskmanger.service.TaskService;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }
    @PostMapping()
    public Task createTask(@RequestBody CreateTaskRequest request){
        return taskService.createTask(request);

    }

    @GetMapping()
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id);


    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id,@RequestBody UpdateTaskRequest request){
        return taskService.updateTask(id,request);
    }

    @DeleteMapping("/{id}")
    public  String deleteTask(@PathVariable Long id){
         taskService.deleteTask(id);
        return "Task deleted successfully";

    }

}
