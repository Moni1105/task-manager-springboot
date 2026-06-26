package com.sample.taskmanger.dto;
import com.sample.taskmanger.model.TaskStatus;
import com.sample.taskmanger.model.TaskPriority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;


@Data
public class UpdateTaskRequest {
    @NotBlank(message = "title cannot be blank")
    private  String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    @FutureOrPresent(message="Due Date cannot be in past date")
    private LocalDate dueDate;


}
