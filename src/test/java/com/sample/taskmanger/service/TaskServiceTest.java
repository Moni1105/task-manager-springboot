package com.sample.taskmanger.service;

import com.sample.taskmanger.dto.CreateTaskRequest;
import com.sample.taskmanger.dto.UpdateTaskStatusRequest;
import com.sample.taskmanger.exception.TaskNotFoundException;
import com.sample.taskmanger.model.Task;
import com.sample.taskmanger.model.TaskPriority;
import com.sample.taskmanger.model.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void createTaskShouldCreateTaskWithDefaultStatusAndGeneratedId() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Learn unit testing");
        request.setDescription("Practice JUnit");
        request.setPriority(TaskPriority.HIGH);

        Task task = taskService.createTask(request);

        assertNotNull(task.getId());
        assertEquals("Learn unit testing", task.getTitle());
        assertEquals("Practice JUnit", task.getDescription());
        assertEquals(TaskPriority.HIGH, task.getPriority());
        assertEquals(TaskStatus.PENDING, task.getStatus());
        assertNotNull(task.getCreatedAt());
        assertNotNull(task.getUpdatedAt());
    }

    @Test
    void getTaskByIdShouldReturnTaskWhenTaskExists() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Read Spring Boot docs");

        Task createdTask = taskService.createTask(request);

        Task foundTask = taskService.getTaskById(createdTask.getId());

        assertEquals(createdTask.getId(), foundTask.getId());
        assertEquals("Read Spring Boot docs", foundTask.getTitle());
    }

    @Test
    void getTaskByIdShouldThrowExceptionWhenTaskDoesNotExist() {
        assertThrows(TaskNotFoundException.class, () -> taskService.getTaskById(999L));
    }

    @Test
    void updateTaskStatusShouldUpdateOnlyStatus() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Finish task manager");
        Task createdTask = taskService.createTask(request);

        UpdateTaskStatusRequest statusRequest = new UpdateTaskStatusRequest();
        statusRequest.setStatus(TaskStatus.COMPLETED);

        Task updatedTask = taskService.updateTaskStatus(createdTask.getId(), statusRequest);

        assertEquals(TaskStatus.COMPLETED, updatedTask.getStatus());
        assertEquals("Finish task manager", updatedTask.getTitle());
    }

    @Test
    void getAllTasksShouldFilterByStatusAndPriority() {
        CreateTaskRequest highRequest = new CreateTaskRequest();
        highRequest.setTitle("High priority task");
        highRequest.setPriority(TaskPriority.HIGH);
        taskService.createTask(highRequest);

        CreateTaskRequest lowRequest = new CreateTaskRequest();
        lowRequest.setTitle("Low priority task");
        lowRequest.setPriority(TaskPriority.LOW);
        taskService.createTask(lowRequest);

        List<Task> highPriorityTasks = taskService.getAllTasks(null, TaskPriority.HIGH);

        assertEquals(1, highPriorityTasks.size());
        assertEquals("High priority task", highPriorityTasks.get(0).getTitle());
    }
}