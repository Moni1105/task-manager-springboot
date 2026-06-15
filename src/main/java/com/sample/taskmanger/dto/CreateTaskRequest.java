package com.sample.taskmanger.dto;
import com.sample.taskmanger.model.TaskPriority;
import lombok.Data;
import  java.time.LocalDate;

@Data
public class CreateTaskRequest {
    private String title;
    private String description;
    private TaskPriority priority;
    private LocalDate dueDate;
}
