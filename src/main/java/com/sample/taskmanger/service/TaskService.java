package com.sample.taskmanger.service;


import com.sample.taskmanger.exception.TaskNotFoundException;
import org.springframework.stereotype.Service;
import com.sample.taskmanger.model.Task;
import com.sample.taskmanger.model.TaskPriority;
import com.sample.taskmanger.model.TaskStatus;
import com.sample.taskmanger.dto.CreateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskStatusRequest;

import  java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import  java.time.LocalDateTime;


@Service
public class TaskService {
    private final Map<Long,Task> tasks=new ConcurrentHashMap<>();
    private final AtomicLong idGenerator=new AtomicLong(1);

    public Task createTask(CreateTaskRequest request) {
        LocalDateTime now = LocalDateTime.now();

        Task task = new Task();
        task.setId(idGenerator.getAndIncrement());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority() == null ? TaskPriority.MEDIUM : request.getPriority());
        task.setStatus(TaskStatus.PENDING);
        task.setDueDate(request.getDueDate());
        task.setCreatedAt(now);
        task.setUpdatedAt(now);
        tasks.put(task.getId(),task);
        return task;
    }
    public List<Task> getAllTasks(TaskStatus status, TaskPriority priority){
        return tasks.values().stream().
                filter(task -> status==null||task.getStatus()==status)
                .filter(task -> priority==null||task.getPriority()==priority)
                .toList();
        //return new ArrayList<>(tasks.values());

    }
    public Task getTaskById(Long id){
        Task task= tasks.get(id);
        if(task==null){
            throw new TaskNotFoundException(id);
        }
        return task;
    }

    public Task updateTask(Long id, UpdateTaskRequest request){
        Task existingTask=tasks.get(id);
        if(existingTask==null){
             throw new TaskNotFoundException(id);
        }
        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setStatus(request.getStatus());
        existingTask.setPriority(request.getPriority());
        existingTask.setDueDate(request.getDueDate());
        existingTask.setUpdatedAt(LocalDateTime.now());

        return existingTask;

    }

    public boolean deleteTask(Long id){
         if(tasks.remove(id)==null){
             throw new TaskNotFoundException(id);
         }
         return  true;
    }
    public Task updateTaskStatus(Long id, UpdateTaskStatusRequest request){
        Task existingtask=tasks.get(id);
        if(existingtask==null){
            throw new TaskNotFoundException(id);
        }
            existingtask.setStatus(request.getStatus());
            existingtask.setUpdatedAt(LocalDateTime.now());
        return existingtask;

    }




}
