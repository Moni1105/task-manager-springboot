package com.sample.taskmanger.dto;
import lombok.Data;
import com.sample.taskmanger.model.TaskStatus;
import jakarta.validation.constraints.NotNull;
@Data
public class UpdateTaskStatusRequest {
    @NotNull(message = "Task status is Required")
    private TaskStatus status;
}
