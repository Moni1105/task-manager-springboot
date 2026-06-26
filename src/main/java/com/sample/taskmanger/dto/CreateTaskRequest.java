package com.sample.taskmanger.dto;
import com.sample.taskmanger.model.TaskPriority;
import lombok.Data;
import  java.time.LocalDate;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;

@Data
public class CreateTaskRequest {

    @NotBlank(message="title is required")
    private String title;
    private String description;
    private TaskPriority priority;
    @FutureOrPresent(message="Due Date cannot be in past date")
    private LocalDate dueDate;
}
