package com.sample.taskmanger.dto;
import com.sample.taskmanger.model.TaskStatus;
import com.sample.taskmanger.model.TaskPriority;
import lombok.Data;
import java.time.LocalDate;

@Data
public class UpdateTaskRequest {
    private  String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDate dueDate;


}
